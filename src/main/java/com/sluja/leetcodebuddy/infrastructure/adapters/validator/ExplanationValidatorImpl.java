package com.sluja.leetcodebuddy.infrastructure.adapters.validator;

import java.util.List;
import java.util.Locale;

import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import com.sluja.leetcodebuddy.application.ports.validator.ExplanationValidator;
import com.sluja.leetcodebuddy.application.ports.validator.ValidationException;

import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

@Component
@ConfigurationProperties(prefix = "denylist")
@Getter
@Setter
@Slf4j
public class ExplanationValidatorImpl implements ExplanationValidator {

    private List<String> algorithms;
    private List<String> dataStructures;

    private static final String GOAL_HEADER = "## Goal";
    private static final String WALKTHROUGH_HEADER = "## Small Walkthrough";

    @Override
    public void validate(final String explanation) throws ValidationException {
        if (StringUtils.isBlank(explanation)) {
            throw new ValidationException("Explanation cannot be null or blank");
        }

        validateStructure(explanation);
        validateDenylist(explanation);

        log.info("Explanation validation passed");
    }

    private void validateStructure(final String explanation) throws ValidationException {
        if (!explanation.contains(GOAL_HEADER)) {
            throw new ValidationException("Explanation must contain '## Goal' section");
        }

        if (!explanation.contains(WALKTHROUGH_HEADER)) {
            throw new ValidationException("Explanation must contain '## Small Walkthrough' section");
        }

        final int goalIndex = explanation.indexOf(GOAL_HEADER);
        final int walkthroughIndex = explanation.indexOf(WALKTHROUGH_HEADER);

        if (goalIndex >= walkthroughIndex) {
            throw new ValidationException("'## Goal' must appear before '## Small Walkthrough'");
        }
    }

    private void validateDenylist(final String explanation) throws ValidationException {
        final String lowerExplanation = explanation.toLowerCase(Locale.ROOT);
        validateAlgorithm(lowerExplanation);
        validateDataStructure(lowerExplanation);
    }

    private void validateAlgorithm(final String lowerExplanation) throws ValidationException {
        if (algorithms != null) {
            for (String algorithm : algorithms) {
                if (lowerExplanation.contains(algorithm.toLowerCase(Locale.ROOT))) {
                    throw new ValidationException(String.format("Explanation contains forbidden algorithm name: '%s'", algorithm));
                }
            }
        }
    }

    private void validateDataStructure(final String lowerExplanation) throws ValidationException {
        if (dataStructures != null) {
            for (String dataStructure : dataStructures) {
                if (lowerExplanation.contains(dataStructure.toLowerCase(Locale.ROOT))) {
                    throw new ValidationException(String.format("Explanation contains forbidden data structure name: '%s'", dataStructure));
                }
            }
        }
    }
    
}

