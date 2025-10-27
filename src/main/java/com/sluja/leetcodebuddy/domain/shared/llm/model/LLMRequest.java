package com.sluja.leetcodebuddy.domain.shared.llm.model;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public abstract class LLMRequest {

    protected String systemMessage;
    protected String userMessage;
    protected String model;
    protected List<LLMTool> tools = new ArrayList<>();
}
