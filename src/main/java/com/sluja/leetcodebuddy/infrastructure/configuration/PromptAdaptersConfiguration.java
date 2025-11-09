package com.sluja.leetcodebuddy.infrastructure.configuration;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.sluja.leetcodebuddy.domain.ports.prompt.SystemPromptProvider;
import com.sluja.leetcodebuddy.infrastructure.adapters.prompt.PropertiesSystemPromptProvider;

@Configuration
@EnableConfigurationProperties(PropertiesSystemPromptProvider.class)
public class PromptAdaptersConfiguration {

    @Bean
    public SystemPromptProvider systemPromptProvider(final PropertiesSystemPromptProvider propertiesSystemPromptProvider) {
        return propertiesSystemPromptProvider;
    }
}

