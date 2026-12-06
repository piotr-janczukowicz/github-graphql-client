package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubAddPullRequestReviewThreadReplyInput(
        String body,
        @Nullable String clientMutationId,
        @Nullable String pullRequestReviewId,
        String pullRequestReviewThreadId) {
    public GitHubAddPullRequestReviewThreadReplyInput {
        requireNonNull(body, "body");
        requireNonNull(pullRequestReviewThreadId, "pullRequestReviewThreadId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("pullRequestReviewId", pullRequestReviewId)
                .value("pullRequestReviewThreadId", pullRequestReviewThreadId)
                .build();
    }
}
