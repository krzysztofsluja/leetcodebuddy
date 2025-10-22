package com.sluja.leetcodebuddy.infrastructure.adapters.llm;

import java.util.List;
import java.util.Map;

import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.converter.BeanOutputConverter;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.ResponseFormat;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import com.sluja.leetcodebuddy.domain.ports.llm.StructuredOutputLLMPort;
import com.sluja.leetcodebuddy.domain.ports.llm.TextLLMPort;
import com.sluja.leetcodebuddy.domain.ports.llm.exception.LLMInteractionFailedException;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMRequest;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMResponse;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class OpenAIAdapter implements TextLLMPort, StructuredOutputLLMPort {

    @NonNull
    private final ChatModel chatModel;

    @Override
    public String generateResponse(final LLMRequest request) throws LLMInteractionFailedException {
        //TODO: w przypadku bledu zwiazanego z modelem (nie istnieje, nie ma dostepu) sprobowac wywolac na domyslnym modelu (z application.properties)
        try {
            final Prompt prompt = prepareTextPrompt(request);
            return chatModel.call(prompt)
                .getResult()
                .getOutput()
                .getText();
        } catch (final Exception e) {
            throw new LLMInteractionFailedException("Failed to generate text response from OpenAI", Map.of("reason", e.getMessage()));
        }
    }

    @Override
    public String getProviderName() {
        return "openai";
    }

    @Override
    public <T extends LLMResponse> T generateResponse(final LLMRequest request, final Class<T> responseClass) throws LLMInteractionFailedException {
        try {
            final BeanOutputConverter<T> outputConverter = new BeanOutputConverter<>(responseClass);
            final Prompt prompt = prepareStructuredOutputPrompt(request, responseClass);
            return outputConverter.convert(chatModel.call(prompt)
                                                        .getResult()
                                                        .getOutput()
                                                        .getText());
        } catch (final Exception e) {
            throw new LLMInteractionFailedException("Failed to generate structured response from OpenAI", Map.of("reason", e.getMessage()));
        }
    }

    private Prompt prepareTextPrompt(final LLMRequest request) {
        final OpenAiChatOptions options = OpenAiChatOptions.builder()
                        .model(request.getModel())
                        .build();
        final SystemMessage systemMessage = new SystemMessage(request.getSystemMessage());
        final UserMessage userMessage = new UserMessage(request.getUserMessage());
        return new Prompt(List.of(systemMessage, userMessage), options);
    }

    private <T> Prompt prepareStructuredOutputPrompt(final LLMRequest request, final Class<T> responseClass) {
        var outputConverter = new BeanOutputConverter<>(responseClass);
        final OpenAiChatOptions options = OpenAiChatOptions.builder()
                        .model(request.getModel())
                        .responseFormat(new ResponseFormat(ResponseFormat.Type.JSON_SCHEMA, outputConverter.getJsonSchema()))
                        .build();
        final SystemMessage systemMessage = new SystemMessage(request.getSystemMessage());
        final UserMessage userMessage = new UserMessage(request.getUserMessage());
        return new Prompt(List.of(systemMessage, userMessage), options);
    }
}
