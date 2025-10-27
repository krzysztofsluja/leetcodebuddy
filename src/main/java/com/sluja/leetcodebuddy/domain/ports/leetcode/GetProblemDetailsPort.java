package com.sluja.leetcodebuddy.domain.ports.leetcode;

import com.sluja.leetcodebuddy.domain.ports.leetcode.exception.ProblemDetailsNotFoundException;
import com.sluja.leetcodebuddy.domain.shared.user.model.ProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.user.model.UserInput;

@FunctionalInterface
public interface GetProblemDetailsPort<T extends ProblemDetails, I extends UserInput> {

    T getProblemDetails(final I input) throws ProblemDetailsNotFoundException;
}
