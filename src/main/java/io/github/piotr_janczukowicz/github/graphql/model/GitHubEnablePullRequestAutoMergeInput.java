package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubEnablePullRequestAutoMergeInput(
        @Nullable String authorEmail,
        @Nullable String clientMutationId,
        @Nullable String commitBody,
        @Nullable String commitHeadline,
        @Nullable String expectedHeadOid,
        @Nullable Boolean includeStack,
        @Nullable GitHubPullRequestMergeMethod mergeMethod,
        String pullRequestId) {
    public GitHubEnablePullRequestAutoMergeInput {
        requireNonNull(pullRequestId, "pullRequestId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("authorEmail", authorEmail)
                .value("clientMutationId", clientMutationId)
                .value("commitBody", commitBody)
                .value("commitHeadline", commitHeadline)
                .value("expectedHeadOid", expectedHeadOid)
                .value("includeStack", includeStack)
                .value("mergeMethod", mergeMethod, GitHubPullRequestMergeMethod::value)
                .value("pullRequestId", pullRequestId)
                .build();
    }
}
