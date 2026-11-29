package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateLabelPayload(
        @Nullable String clientMutationId,
        @Nullable String color,
        @Nullable String description,
        String id,
        @Nullable String name) {
    public UpdateLabelPayload {
        requireNonNull(id, "id");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("color", color)
                .value("description", description)
                .value("id", id)
                .value("name", name)
                .build();
    }
}
