package com.sluja.leetcodebuddy.infrastructure.configuration;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sluja.leetcodebuddy.application.ports.llm.StructuredOutputLLMPort;
import com.sluja.leetcodebuddy.application.ports.llm.TextLLMPort;
import com.sluja.leetcodebuddy.domain.features.Feature;
import com.sluja.leetcodebuddy.infrastructure.adapters.llm.OpenAIAdapter;

@Configuration
public class LLMAdaptersConfiguration {

    @Bean
    //@Qualifier("testcaseAdapter")
    public StructuredOutputLLMPort testcaseOpenAIAdapter(
            @Value("${llm.openai.testcase-model-name:gpt-4o-mini}") final String modelName,
            final ChatModel chatModel,
            final ChatClient.Builder chatClientBuilder
    ) {
        final ChatClient chatClient = chatClientBuilder.build();
        return new OpenAIAdapter(modelName, Feature.GENERATE_TEST_CASE, chatModel, chatClient);
    }

    @Bean
    //@Qualifier("explanationAdapter")
    public TextLLMPort explanationOpenAIAdapter(
            @Value("${llm.openai.explanation-model-name:o3-mini}") final String modelName,
            final ChatModel chatModel,
            final ChatClient.Builder chatClientBuilder
    ) {
        final ChatClient chatClient = chatClientBuilder.build();
        return new OpenAIAdapter(modelName, Feature.EXPLAIN_ME, chatModel, chatClient);
    }
}

