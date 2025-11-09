package com.sluja.leetcodebuddy.infrastructure.adapters.prompt;

import java.util.Map;
import java.util.Optional;

import org.springframework.boot.context.properties.ConfigurationProperties;

import com.sluja.leetcodebuddy.domain.ports.prompt.SystemPromptProvider;

import lombok.Setter;

//@Component
@ConfigurationProperties
public class PropertiesSystemPromptProvider implements SystemPromptProvider {

    public record PromptConfig(String system) {

    }
    
    @Setter
    private Map<String, PromptConfig> prompts;

    @Override
    public String getSystemPrompt(final String promptKey, final Map<String, String> placeholders) {
        final Optional<PromptConfig> promptConfig = Optional.ofNullable(prompts.get(promptKey));
        return promptConfig.map(config -> {
            String prompt = config.system();
            for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                prompt = prompt.replace(String.format("{%s}", entry.getKey()), entry.getValue());
            }
            return prompt;
        }).orElseThrow(() -> new IllegalArgumentException("Prompt not found for key: " + promptKey));
    }
}


