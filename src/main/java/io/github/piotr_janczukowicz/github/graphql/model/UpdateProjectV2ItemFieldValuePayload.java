package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateProjectV2ItemFieldValuePayload(
        @Nullable String clientMutationId, String fieldId, String itemId, String projectId, ProjectV2FieldValue value) {
    public UpdateProjectV2ItemFieldValuePayload {
        requireNonNull(fieldId, "fieldId");
        requireNonNull(itemId, "itemId");
        requireNonNull(projectId, "projectId");
        requireNonNull(value, "value");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fieldId", fieldId)
                .value("itemId", itemId)
                .value("projectId", projectId)
                .value("value", value, ProjectV2FieldValue::toVariable)
                .build();
    }
}
