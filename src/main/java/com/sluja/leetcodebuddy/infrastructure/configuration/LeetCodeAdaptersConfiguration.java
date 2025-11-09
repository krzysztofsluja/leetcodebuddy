package com.sluja.leetcodebuddy.infrastructure.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

import com.sluja.leetcodebuddy.domain.ports.leetcode.GetProblemDetailsPort;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;
import com.sluja.leetcodebuddy.infrastructure.adapters.leetcode.LeetCodeAPIAdapter;
import com.sluja.leetcodebuddy.infrastructure.adapters.leetcode.LeetCodeProblemDetailsMapper;

@Configuration
public class LeetCodeAdaptersConfiguration {

    @Bean
    public GetProblemDetailsPort<LeetCodeProblemDetails, LeetCodeProblemSlug> getProblemDetailsPort(
            final WebClient.Builder webClientBuilder,
            @Value("${leetcode.api.url}") final String leetcodeApiUrl,
            @Value("${leetcode.api.get-problem-details-path}") final String getProblemDetailsPath,
            final LeetCodeProblemDetailsMapper leetCodeProblemDetailsMapper
    ) {
        return new LeetCodeAPIAdapter(webClientBuilder, leetcodeApiUrl, getProblemDetailsPath, leetCodeProblemDetailsMapper);
    }
}

