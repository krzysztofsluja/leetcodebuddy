package com.sluja.leetcodebuddy.infrastructure.adapters.leetcode;

import org.apache.commons.lang3.EnumUtils;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDifficulty;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;

@Mapper(componentModel = "spring")
public interface LeetCodeProblemDetailsMapper {

    @Mapping(target = "questionSlug", source = "slug")
    @Mapping(target = "difficulty", expression = "java(mapDifficulty(dto.difficulty()))")
    LeetCodeProblemDetails toDomain(LeetCodeProblemDetailsDTO dto, LeetCodeProblemSlug slug);

    default LeetCodeProblemDifficulty mapDifficulty(String difficulty) {
        if (difficulty == null) {
            return LeetCodeProblemDifficulty.UNKNOWN;
        }
        return EnumUtils.getEnumIgnoreCase(
            LeetCodeProblemDifficulty.class,
            difficulty.toUpperCase(),
            LeetCodeProblemDifficulty.UNKNOWN
        );
    }
}
