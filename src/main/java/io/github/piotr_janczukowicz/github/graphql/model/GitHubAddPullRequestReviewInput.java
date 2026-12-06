package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubAddPullRequestReviewInput(
        @Nullable String body,
        @Nullable String clientMutationId,
        @Nullable List<GitHubDraftPullRequestReviewComment> comments,
        @Nullable String commitOID,
        @Nullable GitHubPullRequestReviewEvent event,
        String pullRequestId,
        @Nullable List<GitHubDraftPullRequestReviewThread> threads) {
    public GitHubAddPullRequestReviewInput {
        comments = ListUtils.copy(comments);
        requireNonNull(pullRequestId, "pullRequestId");
        threads = ListUtils.copy(threads);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .values("comments", comments, GitHubDraftPullRequestReviewComment::toVariable)
                .value("commitOID", commitOID)
                .value("event", event, GitHubPullRequestReviewEvent::value)
                .value("pullRequestId", pullRequestId)
                .values("threads", threads, GitHubDraftPullRequestReviewThread::toVariable)
                .build();
    }
}
