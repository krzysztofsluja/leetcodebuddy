package com.sluja.leetcodebuddy.application.ports.llm;

import com.sluja.leetcodebuddy.application.ports.llm.exception.LLMInteractionFailedException;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMRequest;

public interface TextLLMPort extends LLMInteractionPort {

    String generateResponse(final LLMRequest request) throws LLMInteractionFailedException;
}
