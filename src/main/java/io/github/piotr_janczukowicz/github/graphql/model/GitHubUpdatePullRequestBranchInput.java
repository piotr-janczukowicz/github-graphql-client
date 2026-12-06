package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdatePullRequestBranchInput(
        @Nullable String clientMutationId,
        @Nullable String expectedHeadOid,
        String pullRequestId,
        @Nullable GitHubPullRequestBranchUpdateMethod updateMethod) {
    public GitHubUpdatePullRequestBranchInput {
        requireNonNull(pullRequestId, "pullRequestId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("expectedHeadOid", expectedHeadOid)
                .value("pullRequestId", pullRequestId)
                .value("updateMethod", updateMethod, GitHubPullRequestBranchUpdateMethod::value)
                .build();
    }
}
