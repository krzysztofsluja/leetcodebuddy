package com.sluja.leetcodebuddy.infrastructure.adapters.llm;

import org.apache.commons.collections4.CollectionUtils;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClient.ChatClientRequestSpec;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import com.sluja.leetcodebuddy.application.ports.llm.StructuredOutputLLMPort;
import com.sluja.leetcodebuddy.application.ports.llm.TextLLMPort;
import com.sluja.leetcodebuddy.application.ports.llm.exception.LLMInteractionFailedException;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMRequest;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMResponse;

import lombok.extern.slf4j.Slf4j;

@Component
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
        /* try {
            final Prompt prompt = prepareTextPrompt(request);
            return chatModel.call(prompt)
                .getResult()
                .getOutput()
                .getText();
        } catch (final Exception e) {
            throw new LLMInteractionFailedException("Failed to generate text response from OpenAI", Map.of("reason", e.getMessage()));
        } */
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
/*         try {
            final BeanOutputConverter<T> outputConverter = new BeanOutputConverter<>(responseClass);
            final Prompt prompt = prepareStructuredOutputPrompt(request, responseClass);
            return outputConverter.convert(chatModel.call(prompt)
                                                        .getResult()
                                                        .getOutput()
                                                        .getText());
        } catch (final Exception e) {
            throw new LLMInteractionFailedException("Failed to generate structured response from OpenAI", Map.of("reason", e.getMessage()));
        } */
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
        if(CollectionUtils.isNotEmpty(request.getTools())) {
            requestSpec.tools(request.getTools());
        }
        return requestSpec;
    }
}
