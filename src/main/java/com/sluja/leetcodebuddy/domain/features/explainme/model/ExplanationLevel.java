package com.sluja.leetcodebuddy.domain.features.explainme.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum ExplanationLevel {
    BEGINNER("""
        - Use simple, everyday language that a 5-year-old could understand
        - Avoid technical jargon and complex terminology
        - Use analogies and real-world examples
        - Break down concepts into very small, digestible pieces
        - Focus on the "what" and "why" rather than implementation details
        - Be encouraging and patient in tone"""),
    ADVANCED("""
        - Use precise technical language and domain-specific terminology
        - Assume strong programming fundamentals and algorithmic knowledge
        - Focus on efficiency, optimization, and edge cases
        - Discuss trade-offs and alternative approaches
        - Be concise and direct in explanations""");

    private final String description;
}

