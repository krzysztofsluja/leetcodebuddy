package com.sluja.leetcodebuddy.domain.features.generatetestcase.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TestCaseDifficulty {
    EASY("""
        - Focus on basic functionality testing
        - Use simple, straightforward inputs
        - Keep test cases relatively small in size
        - Dry run core algorithm behavior"""),
    MEDIUM("""
        - Include moderate complexity scenarios
        - Test boundary conditions (but not edge cases)
        - Use medium-sized inputs
        - Cover multiple solution paths"""),            
    HARD("""
        - Generate complex, challenging scenarios
        - Use larger input sizes where appropriate
        - Test algorithmic efficiency requirements
        - Include intricate cases that test deep understanding
        """);

    final String description;
}
