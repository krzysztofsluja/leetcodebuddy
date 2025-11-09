package com.sluja.leetcodebuddy.infrastructure.adapters.llm;

import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClient.ChatClientRequestSpec;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.lang.NonNull;

import com.sluja.leetcodebuddy.application.ports.llm.StructuredOutputLLMPort;
import com.sluja.leetcodebuddy.application.ports.llm.TextLLMPort;
import com.sluja.leetcodebuddy.application.ports.llm.exception.LLMInteractionFailedException;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMRequest;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public final class OpenAIAdapter extends AbstractLLMAdapter implements TextLLMPort, StructuredOutputLLMPort {

    @NonNull
    private final ChatModel chatModel;

    private final ChatClient chatClient;

    public OpenAIAdapter(final String modelName,
            final ChatModel chatModel,
            final ChatClient chatClient) {
        super(modelName);
        this.chatModel = chatModel;
        this.chatClient = chatClient;
    }

    @Override
    public String generateResponse(final LLMRequest request) throws LLMInteractionFailedException {
        //TODO: w przypadku bledu zwiazanego z modelem (nie istnieje, nie ma dostepu) sprobowac wywolac na domyslnym modelu (z application.properties)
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
                .build());
         if(CollectionUtils.isNotEmpty(request.getToolNames())) {
            requestSpec.toolNames(request.getToolNames().toArray(new String[0]));
        }
        return requestSpec;
    }
}
