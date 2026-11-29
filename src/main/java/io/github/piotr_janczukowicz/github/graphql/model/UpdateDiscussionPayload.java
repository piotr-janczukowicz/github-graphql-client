package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateDiscussionPayload(
        @Nullable String body,
        @Nullable String categoryId,
        @Nullable String clientMutationId,
        String discussionId,
        @Nullable String title) {
    public UpdateDiscussionPayload {
        requireNonNull(discussionId, "discussionId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("categoryId", categoryId)
                .value("clientMutationId", clientMutationId)
                .value("discussionId", discussionId)
                .value("title", title)
                .build();
    }
}
