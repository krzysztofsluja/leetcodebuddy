package com.sluja.leetcodebuddy.domain.ports.llm;

import com.sluja.leetcodebuddy.domain.ports.llm.exception.LLMInteractionFailedException;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMRequest;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMResponse;

public interface StructuredOutputLLMPort<T extends LLMResponse> extends LLMInteractionPort {

    T generateResponse(final LLMRequest request, final Class<T> responseClass) throws LLMInteractionFailedException;
}
