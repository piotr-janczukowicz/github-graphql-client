package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitHubSetPullRequestStatusInput(
        @Nullable String clientMutationId, String pullRequestId, String statusId) {
    public GitHubSetPullRequestStatusInput {
        requireNonNull(pullRequestId, "pullRequestId");
        requireNonNull(statusId, "statusId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("pullRequestId", pullRequestId)
                .value("statusId", statusId)
                .build();
    }
}
