package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateRepositoryCustomPropertyPayload(
        @Nullable List<String> allowedValues,
        @Nullable String clientMutationId,
        @Nullable String defaultValue,
        @Nullable String description,
        String propertyName,
        @Nullable String regex,
        @Nullable Boolean requireExplicitValues,
        @Nullable Boolean required,
        String sourceId,
        CustomPropertyValueType valueType,
        @Nullable RepositoryCustomPropertyValuesEditableBy valuesEditableBy) {
    public CreateRepositoryCustomPropertyPayload {
        allowedValues = ListUtils.copy(allowedValues);
        requireNonNull(propertyName, "propertyName");
        requireNonNull(sourceId, "sourceId");
        requireNonNull(valueType, "valueType");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("allowedValues", allowedValues)
                .value("clientMutationId", clientMutationId)
                .value("defaultValue", defaultValue)
                .value("description", description)
                .value("propertyName", propertyName)
                .value("regex", regex)
                .value("requireExplicitValues", requireExplicitValues)
                .value("required", required)
                .value("sourceId", sourceId)
                .value("valueType", valueType, CustomPropertyValueType::value)
                .value("valuesEditableBy", valuesEditableBy, RepositoryCustomPropertyValuesEditableBy::value)
                .build();
    }
}
