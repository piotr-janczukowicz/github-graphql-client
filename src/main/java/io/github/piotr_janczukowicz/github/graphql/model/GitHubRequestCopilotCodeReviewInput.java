package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRequestCopilotCodeReviewInput(
        @Nullable String clientMutationId,
        String pullRequestId,
        @Nullable GitHubCopilotCodeReviewEffort reviewEffort) {
    public GitHubRequestCopilotCodeReviewInput {
        requireNonNull(pullRequestId, "pullRequestId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("pullRequestId", pullRequestId)
                .value("reviewEffort", reviewEffort, GitHubCopilotCodeReviewEffort::value)
                .build();
    }
}
