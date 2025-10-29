package com.sluja.leetcodebuddy.application.ports.llm;

import com.sluja.leetcodebuddy.application.ports.llm.exception.LLMInteractionFailedException;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMRequest;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMResponse;

public interface StructuredOutputLLMPort extends LLMInteractionPort {

    <T extends LLMResponse> T generateResponse(final LLMRequest request, final Class<T> responseClass) throws LLMInteractionFailedException;
}
