# LeetBuddy MVP — Tech Spec (Hexagonal Architecture)

> **Decision update:** Adopt **Hexagonal (Ports & Adapters)** on top of the current stack to keep the domain independent from frameworks and vendors.  
> **Primary stack:** Java + Spring Boot + PostgreSQL (managed) + Redis + SSE (or WebSocket) for streaming.  
> **Why:** Easy vendor swaps (problem providers, LLMs, cache/DB), safer growth, and easier feature addition without touching infrastructure details.

---

## Scope & PRD highlights (condensed)
- **Features:** _Explain Me_, _Generate Testcases_, _Am I Doing Right?_ (shared thread view).
- **Behavior:** stream results; show **10s info** if still running; **Cancel/Retry**.
- **Constraints:** static analysis only; compliant problem-source API + **short-term caching**; **guest cap 5/day**; **ratings + reason**; **history read-only**.
- **Privacy:** **30-day retention** + **Delete my data**.
- **Perf:** **P50 ≤ 5s**, **P95 ≤ 20s** (soft targets).

---

## Backend (Hexagonal)

### Modules & dependency rules
Multi-module Gradle/Maven; **domain has zero Spring/infra deps**.

```
com.leetbuddy
├─ app/                    # Spring Boot app & wiring (@Configuration)
├─ domain/                 # Pure Java: entities, value objects, domain events
│  ├─ model/
│  └─ port/                # inbound (use cases) & outbound (driven) ports
├─ application/            # Use cases / services (implements inbound ports)
└─ adapters/
   ├─ web/                 # REST/SSE controllers, DTO mappers, security
   ├─ persistence/         # Postgres (JPA/JdbcTemplate), Testcontainers tests
   ├─ cache/               # Redis for short-lived cache and quotas
   ├─ external/            # Problem providers, LLM/model clients
   └─ schedulers/          # Retention jobs, async deletions
```

**Dependency direction:** `app` depends on others; `adapters` depend on `application` & `domain`; `application` depends on `domain`; 
**`domain` depends on nothing**.

### Ports (interfaces)
Inbound (driving) — what the system does:
```java
public interface ExplainProblemUseCase {
  Stream<Token> streamExplanation(ExplainRequest req);
}
public interface GenerateTestsUseCase {
  Stream<Token> streamTests(GenerateTestsRequest req);
}
public interface ValidateAttemptUseCase {
  Stream<Token> streamValidation(ValidateAttemptRequest req);
}
```
Outbound (driven) — what the system needs:
```java
public interface ProblemSourcePort { Problem fetch(ProblemId id); }
public interface ModelPort { ModelStream stream(ModelPrompt prompt); }
public interface QuotaPort { boolean checkAndIncrement(Subject subject, LocalDate day, int limit); }
public interface HistoryPort { void record(ThreadRecord record); List<ThreadRecord> list(UserId userId); }
public interface RatingPort { void save(Rating rating); }
public interface RetentionPort { int purgeOlderThan(Duration d); }
public interface ClockPort { Instant now(); } // testability
```

### Adapters (examples)
- **Web adapter (driving):** Spring MVC/WebFlux controllers invoke inbound ports; SSE via `SseEmitter` or Reactor; auth/CSRF handled here.
- **Persistence adapter (driven):** Postgres (JPA/JdbcTemplate) implements `HistoryPort`, `RatingPort`.
- **Cache + quotas adapter (driven):** Redis implements `QuotaPort` and cache tables.
- **External providers (driven):** `ProblemSourcePort` (e.g., ProviderAAdapter, ProviderBAdapter), `ModelPort` (LLM vendor adapters). Select via config/feature flags.
- **Schedulers (driving):** Spring Scheduling triggers retention use case via `RetentionPort`.

### Wiring
Spring `@Configuration` composes concrete adapters into use cases:
```java
@Bean ExplainProblemUseCase explainUseCase(ModelPort model, ProblemSourcePort problems, QuotaPort quota, HistoryPort history, ClockPort clock) { ... }
```

### Data model (minimal, stable)
- `users(id, email, hash, created_at, ...)`
- `threads(id, user_id?, feature, created_at, status, ...)`
- `messages(id, thread_id, role, content, created_at, ...)` (history surface, read-only)
- `ratings(id, thread_id, score, reason, created_at)`
- Redis keys for `quota:{subject}:{yyyyMMdd}`; optional `problem_cache(problem_id, payload, ttl)`

### Security
- Spring Security in web adapter (cookie sessions or tokens, HTTP-only + SameSite).
- Bean validation + output schema validation inside use cases.
- DB least privilege, TLS, rate limiting, SSRF guards. Audited delete-my-data flow.

### Observability
- Micrometer timers around inbound ports; publish P50/P95; per-feature timeouts.
- Structured logs with correlation id per thread; Actuator health/metrics.

### Scalability & cost
- Stateless nodes + Redis + managed Postgres keeps ops lean; easy horizontal scale.
- Vendor swaps: introduce a new adapter (e.g., `ProviderCProblemAdapter`) with no domain changes; toggle in config.

### Testing strategy
- **Domain/application unit tests** (no Spring) — fast.
- **Adapter tests** with Testcontainers (Postgres/Redis) & WebTestClient for SSE.
- **Contract tests** per port (e.g., `ProblemSourcePort` behavior) to qualify new vendors.
- **ArchUnit** rules to enforce dependency direction.

### How to add a new feature
1. Define request/response in domain.  
2. Add an inbound port (use case) in `application`.  
3. Expose via controller + simple Thymeleaf view.  
4. Reuse existing outbound ports; add new ones only if necessary.

### How to switch vendors
- Create new adapter implementing the appropriate outbound port(s).
- Provide Spring beans with `@Qualifier` or conditional config; flip via environment/feature flag.
- Keep provider-specific DTO mapping inside the adapter.

---

## Frontend (Driving Adapter)

### Primary choice — Server-rendered UI with minimal JS
**Stack:** Spring MVC + **Thymeleaf** (or Mustache) + **HTMX** (+ `htmx-sse`) + **Pico.css** or Bootstrap.

**Mapping to hexagonal:**
- The **web adapter** is a thin controller + presenter layer. Templates are the **presenters** rendering use-case responses.
- Controllers call inbound ports only; no repository/service leakage into controllers.

**Screens**
1. **Home / Start a thread** — feature picker and form.  
2. **Thread view** — composer (per feature), streamed result area, **10s info**, **Cancel/Retry**, **ratings**.  
3. **History** — read-only; detail view only.  
4. **Auth & Settings** — login, privacy, **Delete my data**.  
5. **Guest flow** — show **5/day** cap and guard.

**Alternatives**
- **React/Next.js thin shell** later as another **driving adapter** reusing the same inbound ports.
- **Next.js + Supabase** full-stack path if you intentionally move away from JVM for speed; keep domain contracts to ease a future return to JVM services.

---

## MVP readiness checklist (hexagonal)
- [ ] Domain + ports extracted; no Spring in `domain/`.
- [ ] Use cases (inbound ports) for the 3 features + retention + rating.
- [ ] Adapters: web (SSE), persistence (Postgres), cache/quotas (Redis), external problem provider, model.
- [ ] 10s info + Cancel/Retry behavior wired to inbound ports.
- [ ] Ratings with mandatory reason for ≤3★.
- [ ] Guest cap 5/day enforced via `QuotaPort`.
- [ ] 30-day retention via scheduler + `RetentionPort`.
- [ ] Metrics: P50/P95 dashboards; timeout/circuit-breaker metrics.
- [ ] Contract tests per outbound port; ArchUnit guardrails.
- [ ] Minimal UI (Thymeleaf + HTMX) in web adapter only.

---

## Decision summary
- **Chosen architecture:** Hexagonal (Ports & Adapters) on Spring Boot.  
- **Why now:** Clear vendor abstractions and simpler feature evolution without incurring SPA/frontend complexity.  
- **Risk/mitigation:** Slight up-front abstraction cost → offset with templates, ArchUnit rules, and contract tests.
