package com.sluja.leetcodebuddy.domain.shared.leetcode;

import org.apache.commons.lang3.StringUtils;

import com.sluja.leetcodebuddy.domain.shared.user.model.UserInput;

public record LeetCodeProblemSlug(String questionSlug) implements UserInput {

    public LeetCodeProblemSlug {
        if (StringUtils.isBlank(questionSlug)) {
            throw new IllegalArgumentException("Question slug cannot be blank");
        }
        if (!questionSlug.matches("^[a-z0-9]+-[a-z0-9]+$")) {
            throw new IllegalArgumentException("Question slug must contain only lowercase letters, numbers, and hyphens");
        }
    }
}
