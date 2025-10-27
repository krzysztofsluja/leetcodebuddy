package com.sluja.leetcodebuddy.domain.shared.leetcode;

import java.util.List;
import java.util.Objects;

import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import com.sluja.leetcodebuddy.domain.shared.user.model.ProblemDetails;

public record LeetCodeProblemDetails(LeetCodeProblemSlug questionSlug,
    String title,
    String description,
    LeetCodeProblemDifficulty difficulty,
    List<String> topicTags,
    String exampleTestcases,
    List<String> hints) implements ProblemDetails {

    public LeetCodeProblemDetails {
        if (StringUtils.isBlank(title)) {
            throw new IllegalArgumentException("Title cannot be blank");
        }
        if (StringUtils.isBlank(description)) {
            throw new IllegalArgumentException("Description cannot be blank");
        }
        if (Objects.isNull(difficulty)) {
            throw new IllegalArgumentException("Difficulty cannot be null");
        }
        if (CollectionUtils.isNotEmpty(topicTags)) {
            throw new IllegalArgumentException("Topic tags cannot be empty");
        }
        if(StringUtils.isBlank(exampleTestcases)) {
            throw new IllegalArgumentException("Example testcases cannot be blank");
        }
    }

    /**
     * Returns an empty LeetCodeProblemDetails object that indicates the process of getting problem details
     * could not be completed. This is a domain event representing a failure state.
     * 
     * @param slug The problem slug for which details could not be retrieved
     * @return A LeetCodeProblemDetails object with placeholder values indicating failure
     */
    public static LeetCodeProblemDetails empty(LeetCodeProblemSlug slug) {
        return new LeetCodeProblemDetails(
            slug,
            "PROBLEM_DETAILS_NOT_AVAILABLE",
            "The problem details could not be retrieved. Please try again later or verify the problem exists.",
            LeetCodeProblemDifficulty.UNKNOWN,
            List.of("unavailable"),
            "No test cases available",
            List.of("Problem details could not be loaded")
        );
    }

}
