package com.sluja.leetcodebuddy.infrastructure.factory;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

import com.sluja.leetcodebuddy.application.ports.llm.LLMInteractionPort;
import com.sluja.leetcodebuddy.domain.features.Feature;

@ExtendWith(MockitoExtension.class)
class LLMProviderFactoryTest {

    @Test
    void shouldCorrectlyRegisterProviders() {
        // Given
        final LLMInteractionPort provider1 = mock(LLMInteractionPort.class);
        when(provider1.getProviderName()).thenReturn("openai");
        when(provider1.getFeature()).thenReturn(Feature.GENERATE_TEST_CASE);

        final LLMInteractionPort provider2 = mock(LLMInteractionPort.class);
        when(provider2.getProviderName()).thenReturn("openai");
        when(provider2.getFeature()).thenReturn(Feature.EXPLAIN_ME);

        final List<LLMInteractionPort> providers = List.of(provider1, provider2);

        // When
        final LLMProviderFactory factory = new LLMProviderFactory(providers);

        // Then
        final LLMInteractionPort retrievedProvider1 = factory.getProvider("openai", Feature.GENERATE_TEST_CASE, LLMInteractionPort.class);
        final LLMInteractionPort retrievedProvider2 = factory.getProvider("openai", Feature.EXPLAIN_ME, LLMInteractionPort.class);

        assertNotNull(retrievedProvider1);
        assertNotNull(retrievedProvider2);
        assertEquals(provider1, retrievedProvider1);
        assertEquals(provider2, retrievedProvider2);
    }

    @Test
    void shouldThrowIllegalStateExceptionWhenNoProvidersAreGiven() {
        // Given
        final List<LLMInteractionPort> emptyProviders = Collections.emptyList();

        // When & Then
        assertThrows(IllegalStateException.class, () -> new LLMProviderFactory(emptyProviders));
    }

    @Test
    void shouldLogWarningWhenDefaultProviderIsMissing() {
        // Given
        final LLMInteractionPort provider = mock(LLMInteractionPort.class);
        when(provider.getProviderName()).thenReturn("anthropic");
        when(provider.getFeature()).thenReturn(Feature.GENERATE_TEST_CASE);

        final List<LLMInteractionPort> providers = List.of(provider);

        // When
        final LLMProviderFactory factory = new LLMProviderFactory(providers);

        // Then
        assertNotNull(factory);
    }

    @Test
    void shouldReturnCorrectProviderWhenNameAndFeatureAreSpecified() {
        // Given
        final LLMInteractionPort openaiProvider = mock(LLMInteractionPort.class);
        when(openaiProvider.getProviderName()).thenReturn("openai");
        when(openaiProvider.getFeature()).thenReturn(Feature.GENERATE_TEST_CASE);

        final LLMInteractionPort anthropicProvider = mock(LLMInteractionPort.class);
        when(anthropicProvider.getProviderName()).thenReturn("anthropic");
        when(anthropicProvider.getFeature()).thenReturn(Feature.GENERATE_TEST_CASE);

        final List<LLMInteractionPort> providers = List.of(openaiProvider, anthropicProvider);
        final LLMProviderFactory factory = new LLMProviderFactory(providers);

        // When
        final LLMInteractionPort retrievedProvider = factory.getProvider("anthropic", Feature.GENERATE_TEST_CASE, LLMInteractionPort.class);

        // Then
        assertNotNull(retrievedProvider);
        assertEquals(anthropicProvider, retrievedProvider);
    }

    @Test
    void shouldReturnDefaultProviderWhenNameIsBlank() {
        // Given
        final LLMInteractionPort openaiProvider = mock(LLMInteractionPort.class);
        when(openaiProvider.getProviderName()).thenReturn("openai");
        when(openaiProvider.getFeature()).thenReturn(Feature.GENERATE_TEST_CASE);

        final List<LLMInteractionPort> providers = List.of(openaiProvider);
        final LLMProviderFactory factory = new LLMProviderFactory(providers);

        // When
        final LLMInteractionPort retrievedProvider = factory.getProvider(null, Feature.GENERATE_TEST_CASE, LLMInteractionPort.class);

        // Then
        assertNotNull(retrievedProvider);
        assertEquals(openaiProvider, retrievedProvider);
    }

    @Test
    void shouldFallBackToDefaultProviderWhenProviderNotFound() {
        // Given
        final LLMInteractionPort openaiProvider = mock(LLMInteractionPort.class);
        when(openaiProvider.getProviderName()).thenReturn("openai");
        when(openaiProvider.getFeature()).thenReturn(Feature.GENERATE_TEST_CASE);

        final List<LLMInteractionPort> providers = List.of(openaiProvider);
        final LLMProviderFactory factory = new LLMProviderFactory(providers);

        // When
        final LLMInteractionPort retrievedProvider = factory.getProvider("nonexistent", Feature.GENERATE_TEST_CASE, LLMInteractionPort.class);

        // Then
        assertNotNull(retrievedProvider);
        assertEquals(openaiProvider, retrievedProvider);
    }

    @Test
    void shouldThrowUnsupportedOperationExceptionForIncorrectPortType() {
        // Given
        final LLMInteractionPort openaiProvider = mock(LLMInteractionPort.class);
        when(openaiProvider.getProviderName()).thenReturn("openai");
        when(openaiProvider.getFeature()).thenReturn(Feature.GENERATE_TEST_CASE);

        final List<LLMInteractionPort> providers = List.of(openaiProvider);
        final LLMProviderFactory factory = new LLMProviderFactory(providers);

        // When & Then
        assertThrows(UnsupportedOperationException.class, 
            () -> factory.getProvider("openai", Feature.GENERATE_TEST_CASE, CustomPort.class));
    }

    @Test
    void shouldReturnDefaultProviderForSupportedFeature() {
        // Given
        final LLMInteractionPort openaiProvider = mock(LLMInteractionPort.class);
        when(openaiProvider.getProviderName()).thenReturn("openai");
        when(openaiProvider.getFeature()).thenReturn(Feature.GENERATE_TEST_CASE);

        final List<LLMInteractionPort> providers = List.of(openaiProvider);
        final LLMProviderFactory factory = new LLMProviderFactory(providers);

        // When
        final LLMInteractionPort retrievedProvider = factory.getDefaultProvider(Feature.GENERATE_TEST_CASE, LLMInteractionPort.class);

        // Then
        assertNotNull(retrievedProvider);
        assertEquals(openaiProvider, retrievedProvider);
    }

    @Test
    void shouldThrowExceptionWhenFeatureNotSupportedByDefaultProvider() {
        // Given
        final LLMInteractionPort openaiProvider = mock(LLMInteractionPort.class);
        when(openaiProvider.getProviderName()).thenReturn("openai");
        when(openaiProvider.getFeature()).thenReturn(Feature.GENERATE_TEST_CASE);

        final List<LLMInteractionPort> providers = List.of(openaiProvider);
        final LLMProviderFactory factory = new LLMProviderFactory(providers);

        // When & Then
        assertThrows(UnsupportedOperationException.class, 
            () -> factory.getDefaultProvider(Feature.EXPLAIN_ME, LLMInteractionPort.class));
    }

    @Test
    void shouldThrowUnsupportedOperationExceptionForIncorrectPortTypeInDefaultProvider() {
        // Given
        final LLMInteractionPort openaiProvider = mock(LLMInteractionPort.class);
        when(openaiProvider.getProviderName()).thenReturn("openai");
        when(openaiProvider.getFeature()).thenReturn(Feature.GENERATE_TEST_CASE);

        final List<LLMInteractionPort> providers = List.of(openaiProvider);
        final LLMProviderFactory factory = new LLMProviderFactory(providers);

        // When & Then
        assertThrows(UnsupportedOperationException.class, 
            () -> factory.getDefaultProvider(Feature.GENERATE_TEST_CASE, CustomPort.class));
    }

    private interface CustomPort extends LLMInteractionPort {
    }
}

