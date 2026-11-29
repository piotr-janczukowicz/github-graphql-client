package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CloseDiscussionPayload(
        @Nullable String clientMutationId,
        String discussionId,
        @Nullable DiscussionCloseReason reason) {
    public CloseDiscussionPayload {
        requireNonNull(discussionId, "discussionId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("discussionId", discussionId)
                .value("reason", reason, DiscussionCloseReason::value)
                .build();
    }
}
