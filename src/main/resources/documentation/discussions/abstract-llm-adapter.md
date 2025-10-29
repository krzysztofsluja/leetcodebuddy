
# **Architectural Refactoring Plan: LLM Adapter Configuration**

## **1. Problem Statement**

The current design couples infrastructure concerns with domain objects. Specifically, the `LLMRequest` and its subclasses (e.g., `GenerateTestCaseRequest`) are required to hold LLM configuration like the `modelName`. This violates the principle of separation of concerns, forcing higher-level application components to know about low-level infrastructure details and scattering configuration across the codebase.

## **2. Core Objective**

To refactor the architecture so that LLM model configuration is the exclusive responsibility of the **infrastructure layer**, aligning with Hexagonal Architecture principles. The domain and application layers should be completely unaware of which specific LLM model is being used.

## **3. Final Design Decision: The Abstract Base Class Pattern**

We will implement a robust, "fail-fast" design that enforces correct configuration for all LLM adapters without relying solely on developer discipline.

### **a. Create `AbstractLLMAdapter`**
*   **Location**: This new `abstract class` will be created in the infrastructure layer: `com.sluja.leetcodebuddy.infrastructure.adapters.llm`.
*   **Contract**: It will implement the `LLMInteractionPort` interface.
*   **Constructor Validation**: Its constructor will require the `modelName` as a `String` argument. It will perform a validation check (e.g., `StringUtils.isBlank`) and throw a runtime exception (e.g., `IllegalArgumentException`) if the model name is null or empty. This ensures the application fails on startup if an adapter is misconfigured.
*   **`getModelName()` Implementation**: It will provide a concrete, final implementation of `getModelName()`, which is guaranteed to return a valid, non-blank `String`.

### **b. Update Concrete Adapters (e.g., `OpenAIAdapter`)**
*   Concrete adapters must `extend AbstractLLMAdapter`.
*   They will be forced by the compiler to call `super(modelName)` in their constructor, thereby inheriting the "fail-fast" validation logic. The model name will be injected via Spring (e.g., using `@Value`).

### **c. Preserve Interface Hierarchy**
*   The existing interface hierarchy (`TextLLMPort extends LLMInteractionPort` and `StructuredOutputLLMPort extends LLMInteractionPort`) will **remain unchanged**. These interfaces define the contract for the application layer and are essential for polymorphism.

## **4. Impact on Domain and Request Objects**

*   The `model` field will be removed from the `LLMRequest` class.
*   Constructors for all `LLMRequest` subclasses (e.g., `GenerateTestCaseRequest`) will be simplified, removing the `modelName` parameter.
*   The responsibility for creating `LLMTool`s will be handled by the application service layer, not passed into the request from a primary adapter.

## **5. Outcome**

This design achieves a clean separation of concerns. The adapter configuration is centralized and validated at startup. The domain remains pure, and the application services interact with ports through clear contracts, without needing any knowledge of the underlying infrastructure implementation. This makes the system more robust, maintainable, and architecturally sound.

---

## **Appendix: `LLMTool` Responsibility Decision**

### **A. Topic of Discussion**

A discussion was held regarding whether the responsibility for declaring `LLMTool`s should be moved from the `LLMRequest` to the `AbstractLLMAdapter`, similar to how `modelName` is handled.

### **B. Analysis and Rationale**

We concluded that `LLMTool`s are fundamentally different from `modelName` and should not be moved to the adapter for the following reasons:

*   **Configuration vs. Capability**: `modelName` is static infrastructure **configuration**. In contrast, `LLMTool`s are dynamic, context-specific **business capabilities** required for a particular use case (e.g., a "get problem details" tool is for generating test cases, but not for summarizing text).

*   **Inefficiency and Cost**: If all tools were declared in the adapter, every LLM call would include the definitions for every tool in the system. This would significantly increase token usage and cost, and potentially confuse the LLM with irrelevant options.

*   **Architectural Purity**: The **Application Layer** (the use case implementation) is responsible for orchestrating a business workflow. Deciding which capabilities (tools) are needed for a task is an application-layer concern. Moving this decision to the adapter in the infrastructure layer would violate the dependency rule and create a leaky abstraction.

### **C. Final Decision**

The responsibility for providing `LLMTool`s will **remain with the `LLMRequest` object**. The `tools` property will not be moved to the `AbstractLLMAdapter`. The application service will continue to instantiate requests with the specific tools required for that specific business operation.