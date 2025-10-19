package com.sluja.leetcodebuddy.domain.shared.exception;

import java.util.Map;

import javax.validation.constraints.NotNull;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class BaseApplicationException extends Exception {

    private final String errorMessage;
    private final Map<String, String> errorDetails;

    public BaseApplicationException(@NotNull final String errorMessage) {
        this(errorMessage, Map.of());
    }

}