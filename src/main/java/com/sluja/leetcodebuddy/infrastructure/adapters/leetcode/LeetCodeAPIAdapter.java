package com.sluja.leetcodebuddy.infrastructure.adapters.leetcode;

import java.util.Map;

import org.springframework.web.reactive.function.client.WebClient;

import com.sluja.leetcodebuddy.domain.ports.leetcode.GetProblemDetailsPort;
import com.sluja.leetcodebuddy.domain.ports.leetcode.exception.ProblemDetailsNotFoundException;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemDetails;
import com.sluja.leetcodebuddy.domain.shared.leetcode.LeetCodeProblemSlug;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class LeetCodeAPIAdapter implements GetProblemDetailsPort<LeetCodeProblemDetails, LeetCodeProblemSlug> {

    private final WebClient.Builder webClientBuilder;
    private final String leetcodeApiUrl;
    private final String getProblemDetailsPath;
    private final LeetCodeProblemDetailsMapper leetCodeProblemDetailsMapper;


    @Override
    public LeetCodeProblemDetails getProblemDetails(final LeetCodeProblemSlug slug) throws ProblemDetailsNotFoundException {
        log.info("Fetching problem details for slug: {}", slug.questionSlug());
        WebClient webClient = webClientBuilder.baseUrl(leetcodeApiUrl).build();
        try {
            final LeetCodeProblemDetailsDTO response = webClient.get()
                .uri(uriBuilder -> uriBuilder
                    .path(getProblemDetailsPath)
                    .queryParam("titleSlug", slug.questionSlug())
                    .build())
                .retrieve()
                .bodyToMono(LeetCodeProblemDetailsDTO.class)
                .onErrorMap(e -> new ProblemDetailsNotFoundException("Problem with slug: {} not found".formatted(slug.questionSlug()), Map.of("reason", e.getMessage())))
                .block();
                return leetCodeProblemDetailsMapper.toDomain(response, slug);
        } catch (final Exception e) {
            log.error("Failed to fetch problem details for slug: {}", slug.questionSlug(), e);
            throw new ProblemDetailsNotFoundException("Failed to fetch problem details for slug: {}".formatted(slug.questionSlug()), Map.of("reason", e.getMessage()));
        }
    }

}
