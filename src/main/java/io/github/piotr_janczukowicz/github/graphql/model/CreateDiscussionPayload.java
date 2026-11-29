package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateDiscussionPayload(
        String body, String categoryId, @Nullable String clientMutationId, String repositoryId, String title) {
    public CreateDiscussionPayload {
        requireNonNull(body, "body");
        requireNonNull(categoryId, "categoryId");
        requireNonNull(repositoryId, "repositoryId");
        requireNonNull(title, "title");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("categoryId", categoryId)
                .value("clientMutationId", clientMutationId)
                .value("repositoryId", repositoryId)
                .value("title", title)
                .build();
    }
}
