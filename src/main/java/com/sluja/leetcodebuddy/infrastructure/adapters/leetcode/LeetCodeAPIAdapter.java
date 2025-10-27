package com.sluja.leetcodebuddy.infrastructure.adapters.leetcode;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import com.sluja.leetcodebuddy.domain.ports.leetcode.GetProblemDetailsPort;
import com.sluja.leetcodebuddy.domain.ports.leetcode.exception.ProblemDetailsNotFoundException;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class LeetCodeAPIAdapter implements GetProblemDetailsPort<LeetCodeProblemDetails, LeetCodeProblemSlug> {

    private final WebClient.Builder webClientBuilder;

    @Value("${leetcode.api.url}")
    private String leetcodeApiUrl;
    @Value("${leetcode.api.get-problem-details-path}")
    private String getProblemDetailsPath;


    @Override
    public LeetCodeProblemDetails getProblemDetails(final LeetCodeProblemSlug slug) throws ProblemDetailsNotFoundException {
        log.info("Fetching problem details for slug: {}", slug.questionSlug());
        WebClient webClient = webClientBuilder.baseUrl(leetcodeApiUrl).build();
        try {
            return webClient.get()
                .uri(uriBuilder -> uriBuilder
                    .path(getProblemDetailsPath)
                    .queryParam("titleSlug", slug.questionSlug())
                    .build())
                .retrieve()
                .bodyToMono(LeetCodeProblemDetails.class)
                .onErrorMap(e -> new ProblemDetailsNotFoundException("Problem with slug: {} not found".formatted(slug.questionSlug()), Map.of("reason", e.getMessage())))
                .block();
        } catch (final Exception e) {
            log.error("Failed to fetch problem details for slug: {}", slug.questionSlug(), e);
            throw new ProblemDetailsNotFoundException("Failed to fetch problem details for slug: {}".formatted(slug.questionSlug()), Map.of("reason", e.getMessage()));
        }
    }

}
