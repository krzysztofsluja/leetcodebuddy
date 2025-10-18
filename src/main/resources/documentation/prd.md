# Product Requirements Document (PRD) - LeetBuddy MVP

## 1. Product Overview
LeetBuddy is an assistant that helps programmers practice LeetCode-style problems more effectively by providing many helpful features during practising like explaining problems clearly, generating thoughtful test cases, and giving quick static feedback on user-submitted code. 
However, the MVP focuses on three features delivered in a tabbed, chat-like interface: Generating Testcases, Explain Me, and Am I Doing Right?.
The MVP is designed to run locally without accounts: no registration/login, no quotas, no ratings/CTAs, no analytics, and no cross-device history.

The interface uses a mandatory feature picker (tabs) with lightweight controls (radio/select, numeric inputs) and optional slash-commands which are intended for power users who love working only with keyboard instead of clicking the options on the screen. 
Each feature provides default config:
-  Explain Me produces a mid-level explanation 
-  Generating Testcases defaults to one medium-difficulty testcase
-  Am I Doing Right? preselects the first language in the selector.

The system fetches problem statements and constraints via a compliant API with short-term caching and never scrapes; if fetching fails, users can paste the problem description.



## 2. User Problem
Many LeetCode problems have underspecified descriptions and insufficient or weak example testcases. Users must search for better explanations or craft stronger tests, which slows practice and distracts from building problem-solving skills. LeetBuddy reduces this friction by providing clearer explanations, stronger testcases, and quick static validation of a user’s approach, enabling users to stay focused on learning.

Primary target users are programmers at all levels who want to improve problem-solving skills. The product adapts outputs to the user’s level rather than enforcing rigid personas.
Thanks to that we can aim at wide range of users and they can get answers and help accordingly to the experience.

## 3. Functional Requirements

Each feature requires question/problem title comming from LeetCode - it is used to get problem description from API. If it fails, user is asked to provide description of the desired problem.

### 3.1 Explain Me
1. Input: problem title 
2. Output: simplified, level-appropriate explanation with optional ASCII sketches. Do not name explicit algorithms or data structures. Response template must follow: Goal → Small Walkthrough → Optional sketch.
3. Enforce content policy via a server-side schema validator (allowlist/denylist) that rejects disallowed structures (for example, named algorithms) and enforces the template. 
4. Defaults: explanation assumes a mid-level programmer audience; user can adjust level in controls or via slash-commands (for powerusers). 
5. Performance UX: provide cancel and retry; hard timeout is 25 seconds.

### 3.2 Generating Testcases
1. Input: problem title, desired difficulty (easy/medium/hard) and testcase count (1–3). 
2. Default is 1 medium testcase. fileciteturn0file1 fileciteturn0file0
3. Constraints: testcases must respect fetched constraints and must differ from example cases in the problem statement. Validate generated cases server-side before returning. 
4. Performance UX and fallback behavior match Explain Me.

### 3.3 Am I Doing Right?
1. Input: problem title for context and user code. 
2. Supported languages for MVP: Java and Python. The language selector defaults to the first option; users can change it by defining preffered language in settings.
3. Static analysis only (no code execution). 
4. Output format: VALID or INVALID verdict plus 2–3 strengths, 2–3 cautions, and a brief encouragement message.
5. Performance UX and fallback behavior match Explain Me.

### 3.4 Common UX and Platform
1. Mandatory feature picker with tabbed chat threads; each thread is bound to one feature. Minimal control set via radio/select and numeric inputs; optional slash-commands.
2. External content: use a compliant API with caching; never scrape. Provide inline paste fallback when fetching fails.
3. Reliability and safety: server-side validation of inputs and outputs; denylist/allowlist enforcement for responses.
4. Local run and configuration: the app runs locally; provide a `.env-sample` file for configuring the compliant API key.
5. Timeouts and control: hard timeout is 25 seconds per feature; cancel and retry are available.

### 3.5 Delivery and Process
1. Target: 1-month MVP with weekly goals and a Definition-of-Done checklist covering schema validation and 25s hard timeout behavior.
2. Local-only distribution: provide a `.env-sample` file; users run the app locally after filling in their API key.

## 4. Product Boundaries
In scope for MVP:
- Three features: Generating Testcases, Explain Me, Am I Doing Right?. 
- Simple tabbed chat UI.

Explicitly out of scope for MVP:
- Continue past conversations (history is view-only for logged-in users).
- Next steps, analyze complexity, or similar post-solution guidance features.
- Sharing conversations; community features such as chats/forums/blogs.
- User-defined features or feature auto-recognition; users must explicitly choose a feature.
- Code execution in Am I Doing Right? (static analysis only).
- Mock Interview platform

Known open items to finalize before release: 
- fixed language order in the selector; 
- select compliant problem provider and document `.env-sample` variables. 

## 5. User Stories
Note: Each story is independent and testable; IDs provide traceability.

### 5.1 Explain Me
- ID: US-001  
  Title: Start Explain Me with problem title  
  Description: As a user, I select Explain Me, provide a problem title, and get a simplified explanation after the system fetches the problem.  
  Acceptance Criteria:  
  - Given I am on the Explain Me tab, when I enter a valid LeetCode problem title and submit, then the system fetches description and constraints and returns an explanation using the Goal → Small Walkthrough → Optional sketch template.  
  - The explanation avoids naming explicit algorithms or data structures.  
  - If fetching fails, the UI prompts me to paste the problem text.

- ID: US-002  
  Title: Mid-level default explanation  
  Description: As a user, I receive an explanation aimed at a mid-level programmer by default.  
  Acceptance Criteria:  
  - By default, tone and depth are set to mid-level; adjusting level via control or slash-command updates subsequent responses.

- ID: US-003  
  Title: Policy-enforced explanation template  
  Description: As a user, I receive explanations that pass a server-side schema validator enforcing the allowed structure.  
  Acceptance Criteria:  
  - Explanations that contain disallowed items (for example, named algorithms) are rejected and regenerated or the user is prompted to adjust input.  
  - All delivered explanations conform to the three-part template.

- ID: US-004  
  Title: ASCII sketch support  
  Description: As a user, I can see simple ASCII sketches when appropriate.  
  Acceptance Criteria:  
  - When the template includes Optional sketch, ASCII art is rendered in a monospace block and does not overflow the chat width.

- ID: US-005  
  Title: Cancel and retry for Explain Me  
  Description: As a user, I can cancel an in-flight Explain Me request and retry.  
  Acceptance Criteria:  
  - Cancel immediately stops work.  
  - Retry starts a fresh attempt.  
  - Requests exceeding 25 seconds return a standard timeout message with retry.

### 5.2 Generating Testcases
- ID: US-010  
  Title: Generate default medium testcase  
  Description: As a user, I generate one medium-difficulty testcase by default.  
  Acceptance Criteria:  
  - On first open, count defaults to 1 and difficulty defaults to medium.  
  - Submitting generates exactly one testcase labeled medium.

- ID: US-011  
  Title: Configure testcase difficulty and count  
  Description: As a user, I can choose difficulty (easy/medium/hard) and 1–3 cases.  
  Acceptance Criteria:  
  - Controls allow selecting difficulty and count (1–3).  
  - Output contains the requested number of cases at the selected difficulty.

- ID: US-012  
  Title: Respect constraints and avoid example duplication  
  Description: As a user, I receive testcases that honor problem constraints and differ from the examples in the statement.  
  Acceptance Criteria:  
  - Server-side validator checks each generated case against constraints (size, ranges).  
  - A diff check ensures none of the generated cases match any example exactly.  
  - If validation fails, the system regenerates the testcase

- ID: US-013  
  Title: Testcase generation fallback on fetch failure  
  Description: As a user, if fetching the problem fails, I can paste the problem and still get testcases.  
  Acceptance Criteria:  
  - On fetch failure, a paste area appears; submitting pasted text enables generation with the same rules.

- ID: US-014  
  Title: Cancel and retry for testcase generation  
  Description: As a user, I can cancel an in-flight testcase generation request and retry.  
  Acceptance Criteria:  
  - Cancel immediately stops work.  
  - Retry starts a fresh attempt.  
  - Requests exceeding 25 seconds return a standard timeout message with retry.

### 5.3 Am I Doing Right?
- ID: US-020  
  Title: Submit code for static verdict  
  Description: As a user, I submit my code and receive a VALID or INVALID verdict with strengths, cautions, and encouragement.  
  Acceptance Criteria:  
  - Output includes exactly one verdict token (VALID or INVALID), 2–3 strengths, 2–3 cautions, and a one-line encouragement.  
  - No code execution occurs; analysis is static only.

- ID: US-021  
  Title: Language selection limited to Java/Python  
  Description: As a user, I select Java or Python for analysis; other languages are not available in MVP.  
  Acceptance Criteria:  
  - The language selector contains only Java and Python.  
  - The first language is preselected by default.  
  - Selecting an unsupported language is not possible via the UI.

- ID: US-022  
  Title: Input validation for code submission  
  Description: As a user, I must provide non-empty code within size limits.  
  Acceptance Criteria:  
  - Empty submissions show an inline error and disable submit.  
  - Submissions exceeding size thresholds show an error with guidance to trim.

- ID: US-023  
  Title: Cancel and retry for analysis  
  Description: As a user, I can cancel an in-flight analysis request and retry.  
  Acceptance Criteria:  
  - Cancel immediately stops work.  
  - Retry starts a fresh attempt.  
  - Requests exceeding 25 seconds return a standard timeout message with retry.

### 5.4 Common UX, Access, and Feedback
- ID: US-030  
  Title: Mandatory feature picker  
  Description: As a user, I must select one feature per thread in a tabbed chat.  
  Acceptance Criteria:  
  - Starting a new thread forces a feature selection before input is accepted.  
  - Each thread displays its chosen feature and cannot switch features mid-thread.

- ID: US-031  
  Title: Minimal controls with slash-commands  
  Description: As a user, I can adjust key parameters via simple controls or optional slash-commands.  
  Acceptance Criteria:  
  - Radio/select and numeric inputs are present for key options.  
  - Supported slash-commands mirror available controls.

- ID: US-036  
  Title: Error handling for fetch failures  
  Description: As a user, if problem fetching fails, I’m prompted to paste the problem text.  
  Acceptance Criteria:  
  - A non-blocking error banner appears with a paste area and retry option.  
  - Subsequent flows work with pasted text.

- ID: US-037  
  Title: External content policy compliance  
  Description: As a user, I expect no scraping and compliant API usage.  
  Acceptance Criteria:  
  - All problem fetches use the approved API and cache layer.  
  - If the API is unavailable, the system avoids scraping and offers paste fallback.

- ID: US-038  
  Title: Cancel and retry actions  
  Description: As a user, I can cancel an in-flight request and retry.  
  Acceptance Criteria:  
  - Cancel immediately stops work and clears the progress indicator.  
  - Retry enqueues a fresh request and shows progress.

### 5.5 Performance, Reliability, and Ops
- ID: US-051  
  Title: Hard timeout handling  
  Description: As a user, if a request hits the hard timeout, I get a friendly message and can retry.  
  Acceptance Criteria:  
  - Requests exceeding the timeout return a standard timeout message with retry.  
  - Timeout value is fixed at 25 seconds per feature.

- ID: US-052  
  Title: Feature flags and weekly goals  
  Description: As a team, we can enable features behind flags and iterate against weekly goals.  
  Acceptance Criteria:  
  - A flag exists for each MVP feature and major UX element.  
  - Flags can be toggled per environment without redeploys.

****## 6. Success Metrics
Functional  
- All three features work end-to-end locally.  
- Hard timeout of 25 seconds is enforced; cancel/retry works across features.  

Quality  
- Validator compliance (no named algorithms; template compliance) validated on a sample set.  
- Testcase validity (respects constraints and differs from examples) validated on a sample set.  

Scope discipline  
- No out-of-scope functionality (no accounts, ratings/CTA, quotas, or analytics in MVP).

## 7. Future Plans
- Accounts and authentication (login, view-only history).  
- Guest quotas and abuse protections.  
- Star ratings with reason tags and a post-result sign-up CTA.  
- Analytics/telemetry, dashboards, and soft latency budgets (including 10s info block).  
- Privacy notice and Delete my data controls and retention policies.  
- Additional language support and deeper static analysis.  
- Cloud deployment and feature-flagged releases. 
