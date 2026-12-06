package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubResolveReviewThreadInput(
        @Nullable String clientMutationId,
        @Nullable GitHubPullRequestReviewThreadResolutionReason resolutionReason,
        String threadId) {
    public GitHubResolveReviewThreadInput {
        requireNonNull(threadId, "threadId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("resolutionReason", resolutionReason, GitHubPullRequestReviewThreadResolutionReason::value)
                .value("threadId", threadId)
                .build();
    }
}
