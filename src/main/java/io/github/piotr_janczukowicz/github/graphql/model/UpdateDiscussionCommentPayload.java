package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateDiscussionCommentPayload(
        String body, @Nullable String clientMutationId, String commentId) {
    public UpdateDiscussionCommentPayload {
        requireNonNull(body, "body");
        requireNonNull(commentId, "commentId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("commentId", commentId)
                .build();
    }
}
