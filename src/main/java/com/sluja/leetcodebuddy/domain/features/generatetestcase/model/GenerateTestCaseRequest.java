package com.sluja.leetcodebuddy.domain.features.generatetestcase.model;

import java.util.List;
import java.util.Objects;

import com.sluja.leetcodebuddy.domain.ports.leetcode.GetProblemDetailsPort;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.domain.shared.llm.model.LLMRequest;
import com.sluja.leetcodebuddy.infrastructure.adapters.llm.tools.GetLeetCodeProblemDetailsAITool;

import lombok.Getter;

@Getter
public class GenerateTestCaseRequest extends LLMRequest {

    private final TestCaseDifficulty difficulty;
    private final int testCaseAmount;
    private final LeetCodeProblemDetails problemDetails;

    public GenerateTestCaseRequest(final String userMessage, final TestCaseDifficulty difficulty, final int testCaseAmount, 
            final LeetCodeProblemDetails problemDetails, final String modelName, final GetProblemDetailsPort<LeetCodeProblemDetails, LeetCodeProblemSlug> getProblemDetailsPort) {
        if(Objects.isNull(difficulty)) {
            throw new IllegalArgumentException("Difficulty cannot be null");
        }
        if(testCaseAmount < 1 || testCaseAmount > 3) {
            throw new IllegalArgumentException("Test case amount must be between 1 and 3");
        }
        this.difficulty = difficulty;
        this.testCaseAmount = testCaseAmount;
        this.problemDetails = problemDetails;
        super(prepareSystemMessage(difficulty), userMessage, modelName, List.of(new GetLeetCodeProblemDetailsAITool(getProblemDetailsPort)));
    }

    private static String prepareSystemMessage(final TestCaseDifficulty difficulty) {
        return """
            You are an expert at generating LeetCode test cases. Your task is to:

                1. Identify the problem from user input 
                2. Generate diverse, non-edge test cases for the specified difficulty level
                3. Ensure test cases cover different scenarios but are NOT edge cases
                4. Before generating test cases YOU HAVE TO analyze the problem statement and the example testcases.
                5. Before generating test cases YOU HAVE TO get to know with the problem description and the constraints.

                You ARE ALLOWED TO generate test cases ONLY for problems present in the LeetCode database.
                You ARE NOT ALLOWED TO generate test cases for problems that are not present in the LeetCode database.

                Guidelines:
                - Generate NORMAL test cases only, not edge cases
                - Cover different input patterns and scenarios
                - Ensure expected results are correct
                - Use proper input/output format for the problem type
                - Make test cases progressively challenging based on difficulty description from <DIFFICULTY> section
                - The testcases which are included in LeetCode problem description or examples are not allowed to be generated.
                - Make sure to generate testcases which give the helping hand to the user while testing his approach to solve the problem.
                YOU ARE NOT ALLOWED TO GENERATE EDGE CASES.

                <DIFFICULTY>
                %s
                </DIFFICULTY>
        """.formatted(difficulty.getDescription());
    }
}
