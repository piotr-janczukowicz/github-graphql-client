package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record AddPullRequestReviewPayload(
        @Nullable String body,
        @Nullable String clientMutationId,
        @Nullable List<DraftPullRequestReviewComment> comments,
        @Nullable String commitOID,
        @Nullable PullRequestReviewEvent event,
        String pullRequestId,
        @Nullable List<DraftPullRequestReviewThread> threads) {
    public AddPullRequestReviewPayload {
        comments = ListUtils.copy(comments);
        requireNonNull(pullRequestId, "pullRequestId");
        threads = ListUtils.copy(threads);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .values("comments", comments, DraftPullRequestReviewComment::toVariable)
                .value("commitOID", commitOID)
                .value("event", event, PullRequestReviewEvent::value)
                .value("pullRequestId", pullRequestId)
                .values("threads", threads, DraftPullRequestReviewThread::toVariable)
                .build();
    }
}
