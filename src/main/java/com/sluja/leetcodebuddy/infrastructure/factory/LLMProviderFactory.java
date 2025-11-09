package com.sluja.leetcodebuddy.infrastructure.factory;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.sluja.leetcodebuddy.application.ports.llm.LLMInteractionPort;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class LLMProviderFactory {

    private final Map<String, LLMInteractionPort> providers;
    private final String defaultProvider;

    public LLMProviderFactory(final List<LLMInteractionPort> llmProviders) {
        this.providers = new HashMap<>();
        
        for (LLMInteractionPort provider : llmProviders) {
            final String providerName = provider.getProviderName();
            providers.put(providerName, provider);
            log.info("Registered LLM provider: {}", providerName);
        }
        
        this.defaultProvider = "openai";
        
        if (providers.isEmpty()) {
            throw new IllegalStateException("No LLM providers found. At least one provider must be configured.");
        }
        
        if (!providers.containsKey(defaultProvider)) {
            log.warn("Default provider '{}' not found. Using first available provider.", defaultProvider);
        }
    }

    public <T extends LLMInteractionPort> T getProvider(final String providerName, final Class<T> portType) {
        if (portType == null) {
            throw new IllegalArgumentException("Port type cannot be null");
        }
        
        final String resolvedProviderName = StringUtils.isBlank(providerName)
                ? defaultProvider 
                : providerName.toLowerCase(Locale.ROOT);
        
        final LLMInteractionPort provider = providers.get(resolvedProviderName);
        
        if (provider == null) {
            log.warn("Provider '{}' not found. Falling back to default provider '{}'.", resolvedProviderName, defaultProvider);
            return getDefaultProvider(portType);
        }
        
        if (!portType.isInstance(provider)) {
            throw new UnsupportedOperationException(
                    String.format("Provider '%s' does not support port type '%s'", 
                            resolvedProviderName, portType.getSimpleName())
            );
        }
        
        return portType.cast(provider);
    }

    public <T extends LLMInteractionPort> T getDefaultProvider(final Class<T> portType) {
        if (portType == null) {
            throw new IllegalArgumentException("Port type cannot be null");
        }
        
        final LLMInteractionPort provider = providers.getOrDefault(
                defaultProvider, 
                providers.values().iterator().next()
        );
        
        if (!portType.isInstance(provider)) {
            throw new UnsupportedOperationException(
                    String.format("Default provider '%s' does not support port type '%s'", 
                            defaultProvider, portType.getSimpleName())
            );
        }
        
        return portType.cast(provider);
    }

    public Map<String, LLMInteractionPort> getAllProviders() {
        return Map.copyOf(providers);
    }
}

