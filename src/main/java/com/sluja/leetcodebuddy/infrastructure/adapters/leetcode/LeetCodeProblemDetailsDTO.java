package com.sluja.leetcodebuddy.infrastructure.adapters.leetcode;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public record LeetCodeProblemDetailsDTO(
    @JsonProperty("questionTitle") String title,
    @JsonProperty("question") String description,
    String difficulty,
    @JsonProperty("exampleTestcases") String exampleTestcases,
    List<String> hints
) {

}
