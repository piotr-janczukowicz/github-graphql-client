package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record SubmitPullRequestReviewPayload(
        @Nullable String body,
        @Nullable String clientMutationId,
        PullRequestReviewEvent event,
        @Nullable String pullRequestId,
        @Nullable String pullRequestReviewId) {
    public SubmitPullRequestReviewPayload {
        requireNonNull(event, "event");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("event", event, PullRequestReviewEvent::value)
                .value("pullRequestId", pullRequestId)
                .value("pullRequestReviewId", pullRequestReviewId)
                .build();
    }
}
