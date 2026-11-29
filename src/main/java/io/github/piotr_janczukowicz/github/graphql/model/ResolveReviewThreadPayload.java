package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ResolveReviewThreadPayload(
        @Nullable String clientMutationId,
        @Nullable PullRequestReviewThreadResolutionReason resolutionReason,
        String threadId) {
    public ResolveReviewThreadPayload {
        requireNonNull(threadId, "threadId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("resolutionReason", resolutionReason, PullRequestReviewThreadResolutionReason::value)
                .value("threadId", threadId)
                .build();
    }
}
