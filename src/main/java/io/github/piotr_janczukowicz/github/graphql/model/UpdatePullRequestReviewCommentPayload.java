package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdatePullRequestReviewCommentPayload(
        String body, @Nullable String clientMutationId, String pullRequestReviewCommentId) {
    public UpdatePullRequestReviewCommentPayload {
        requireNonNull(body, "body");
        requireNonNull(pullRequestReviewCommentId, "pullRequestReviewCommentId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("pullRequestReviewCommentId", pullRequestReviewCommentId)
                .build();
    }
}
