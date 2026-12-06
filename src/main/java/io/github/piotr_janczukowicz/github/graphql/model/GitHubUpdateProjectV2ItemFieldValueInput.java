package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateProjectV2ItemFieldValueInput(
        @Nullable String clientMutationId,
        String fieldId,
        String itemId,
        String projectId,
        GitHubProjectV2FieldValue value) {
    public GitHubUpdateProjectV2ItemFieldValueInput {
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
                .value("value", value, GitHubProjectV2FieldValue::toVariable)
                .build();
    }
}
