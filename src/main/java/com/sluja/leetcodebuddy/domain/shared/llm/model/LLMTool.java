package com.sluja.leetcodebuddy.domain.shared.llm.model;

import java.util.function.Function;

public interface LLMTool<RQT, RST> extends Function<RQT, RST> {

}
