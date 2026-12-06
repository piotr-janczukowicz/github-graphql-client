package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubDisablePullRequestAutoMergeInput(
        @Nullable String clientMutationId, @Nullable Boolean includeStack, String pullRequestId) {
    public GitHubDisablePullRequestAutoMergeInput {
        requireNonNull(pullRequestId, "pullRequestId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("includeStack", includeStack)
                .value("pullRequestId", pullRequestId)
                .build();
    }
}
