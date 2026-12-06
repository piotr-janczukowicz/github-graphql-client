package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubAddPullRequestReviewThreadInput(
        String body,
        @Nullable String clientMutationId,
        @Nullable Integer line,
        @Nullable String path,
        @Nullable String pullRequestId,
        @Nullable String pullRequestReviewId,
        @Nullable GitHubDiffSide side,
        @Nullable Integer startLine,
        @Nullable GitHubDiffSide startSide,
        @Nullable GitHubPullRequestReviewThreadSubjectType subjectType) {
    public GitHubAddPullRequestReviewThreadInput {
        requireNonNull(body, "body");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("line", line)
                .value("path", path)
                .value("pullRequestId", pullRequestId)
                .value("pullRequestReviewId", pullRequestReviewId)
                .value("side", side, GitHubDiffSide::value)
                .value("startLine", startLine)
                .value("startSide", startSide, GitHubDiffSide::value)
                .value("subjectType", subjectType, GitHubPullRequestReviewThreadSubjectType::value)
                .build();
    }
}
