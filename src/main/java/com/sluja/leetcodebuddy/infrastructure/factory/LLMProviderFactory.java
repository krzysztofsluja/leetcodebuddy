package com.sluja.leetcodebuddy.infrastructure.factory;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.sluja.leetcodebuddy.application.ports.llm.LLMInteractionPort;
import com.sluja.leetcodebuddy.domain.features.Feature;

import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
public class LLMProviderFactory {

    private final Map<String, Map<Feature, LLMInteractionPort>> providers;
    private final String defaultProvider;

    public LLMProviderFactory(final List<LLMInteractionPort> llmProviders) {
        this.providers = new HashMap<>();
        
        for (final LLMInteractionPort provider : llmProviders) {
            final String providerName = provider.getProviderName();
            providers.computeIfAbsent(providerName, k -> new HashMap<>()).put(provider.getFeature(), provider);
            log.info("Registered LLM provider: {} and feature: {}", providerName, provider.getFeature().name());
        }
        
        this.defaultProvider = "openai";
        
        if (providers.isEmpty()) {
            throw new IllegalStateException("No LLM providers found. At least one provider must be configured.");
        }
        
        if (!providers.containsKey(defaultProvider)) {
            log.warn("Default provider '{}' not found. Using first available provider.", defaultProvider);
        }
    }

    public <T extends LLMInteractionPort> T getProvider(final String providerName, 
                        final Feature feature, final Class<T> portType) {
        if (portType == null) {
            throw new IllegalArgumentException("Port type cannot be null");
        }
        
        final String resolvedProviderName = StringUtils.isBlank(providerName)
                ? defaultProvider 
                : providerName.toLowerCase(Locale.ROOT);
        
        final LLMInteractionPort provider = Optional.ofNullable(providers.get(resolvedProviderName))
                .map(p -> p.get(feature))
                .orElseGet(() -> {
                    log.warn("Provider '{}' not found. Falling back to default provider '{}'.", resolvedProviderName, defaultProvider);
                    return getDefaultProvider(feature, portType);
                });
        
        if (!portType.isInstance(provider)) {
            throw new UnsupportedOperationException(
                    String.format("Provider '%s' does not support port type '%s'", 
                            resolvedProviderName, portType.getSimpleName())
            );
        }
        
        return portType.cast(provider);
    }

    public <T extends LLMInteractionPort> T getDefaultProvider(final Feature feature, final Class<T> portType) {
        if (portType == null) {
            throw new IllegalArgumentException("Port type cannot be null");
        }
        
        /* final LLMInteractionPort provider = Optional.ofNullable(providers.get(defaultProvider))
        .map(p -> p.get(feature))
        .orElseThrow(() -> new IllegalStateException(String.format("Default provider '%s' not found for feature '%s'", defaultProvider, feature.name()))); */
        
        final LLMInteractionPort provider = providers.get(defaultProvider).get(feature);

        if (!portType.isInstance(provider)) {
            throw new UnsupportedOperationException(
                    String.format("Default provider '%s' does not support port type '%s'", 
                            defaultProvider, portType.getSimpleName())
            );
        }
        return portType.cast(provider);
    }
}

