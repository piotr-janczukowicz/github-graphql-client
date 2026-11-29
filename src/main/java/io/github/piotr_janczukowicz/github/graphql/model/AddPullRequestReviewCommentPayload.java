package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record AddPullRequestReviewCommentPayload(
        @Nullable String body,
        @Nullable String clientMutationId,
        @Nullable String commitOID,
        @Nullable String inReplyTo,
        @Nullable String path,
        @Nullable Integer position,
        @Nullable String pullRequestId,
        @Nullable String pullRequestReviewId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("commitOID", commitOID)
                .value("inReplyTo", inReplyTo)
                .value("path", path)
                .value("position", position)
                .value("pullRequestId", pullRequestId)
                .value("pullRequestReviewId", pullRequestReviewId)
                .build();
    }
}
