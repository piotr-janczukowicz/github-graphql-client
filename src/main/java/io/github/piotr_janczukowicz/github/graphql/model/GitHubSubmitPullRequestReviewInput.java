package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubSubmitPullRequestReviewInput(
        @Nullable String body,
        @Nullable String clientMutationId,
        GitHubPullRequestReviewEvent event,
        @Nullable String pullRequestId,
        @Nullable String pullRequestReviewId) {
    public GitHubSubmitPullRequestReviewInput {
        requireNonNull(event, "event");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("event", event, GitHubPullRequestReviewEvent::value)
                .value("pullRequestId", pullRequestId)
                .value("pullRequestReviewId", pullRequestReviewId)
                .build();
    }
}
