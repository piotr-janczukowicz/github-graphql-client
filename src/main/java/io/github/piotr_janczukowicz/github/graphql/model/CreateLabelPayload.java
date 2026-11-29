package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateLabelPayload(
        @Nullable String clientMutationId,
        String color,
        @Nullable String description,
        String name,
        String repositoryId) {
    public CreateLabelPayload {
        requireNonNull(color, "color");
        requireNonNull(name, "name");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("color", color)
                .value("description", description)
                .value("name", name)
                .value("repositoryId", repositoryId)
                .build();
    }
}
