package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubDismissPullRequestReviewInput(
        @Nullable String clientMutationId, String message, String pullRequestReviewId) {
    public GitHubDismissPullRequestReviewInput {
        requireNonNull(message, "message");
        requireNonNull(pullRequestReviewId, "pullRequestReviewId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("message", message)
                .value("pullRequestReviewId", pullRequestReviewId)
                .build();
    }
}
