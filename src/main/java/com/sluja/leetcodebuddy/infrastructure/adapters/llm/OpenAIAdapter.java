package com.sluja.leetcodebuddy.infrastructure.adapters.llm;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClient.ChatClientRequestSpec;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.lang.NonNull;

import com.sluja.leetcodebuddy.application.ports.llm.StructuredOutputLLMPort;
import com.sluja.leetcodebuddy.application.ports.llm.TextLLMPort;
import com.sluja.leetcodebuddy.application.ports.llm.exception.LLMInteractionFailedException;
import com.sluja.leetcodebuddy.domain.features.Feature;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMRequest;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public final class OpenAIAdapter extends AbstractLLMAdapter implements TextLLMPort, StructuredOutputLLMPort {

    @NonNull
    private final ChatModel chatModel;

    private final ChatClient chatClient;

    public OpenAIAdapter(final String modelName,
            final Feature feature,
            final ChatModel chatModel,
            final ChatClient chatClient) {
        super(modelName, feature);
        this.chatModel = chatModel;
        this.chatClient = chatClient;
    }

    @Override
    public String generateResponse(final LLMRequest request) throws LLMInteractionFailedException {
       return prepareRequest(request)
                .call()
                .content();
    }

    @Override
    public String getProviderName() {
        return "openai";
    }

    @Override
    public <T extends LLMResponse> T generateResponse(final LLMRequest request, final Class<T> responseClass) throws LLMInteractionFailedException {
        return prepareRequest(request)
                .call()
                .entity(responseClass);
    }

    private ChatClientRequestSpec prepareRequest(final LLMRequest request) {
        final ChatClientRequestSpec requestSpec = chatClient.prompt()
            .system(request.getSystemMessage())
            .user(request.getUserMessage())
            .options(OpenAiChatOptions.builder()
                .model(getModelName())
                .temperature(1D)
                .build());
         if(CollectionUtils.isNotEmpty(request.getToolNames())) {
            requestSpec.toolNames(request.getToolNames().toArray(new String[0]));
        }
        return requestSpec;
    }
}
