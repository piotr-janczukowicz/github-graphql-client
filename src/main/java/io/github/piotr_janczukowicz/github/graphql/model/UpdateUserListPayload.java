package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateUserListPayload(
        @Nullable String clientMutationId,
        @Nullable String description,
        @Nullable Boolean isPrivate,
        String listId,
        @Nullable String name) {
    public UpdateUserListPayload {
        requireNonNull(listId, "listId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("isPrivate", isPrivate)
                .value("listId", listId)
                .value("name", name)
                .build();
    }
}
