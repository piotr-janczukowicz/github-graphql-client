package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateRepositoryCustomPropertyPayload(
        @Nullable List<String> allowedValues,
        @Nullable String clientMutationId,
        @Nullable String defaultValue,
        @Nullable String description,
        @Nullable String regex,
        String repositoryCustomPropertyId,
        @Nullable Boolean requireExplicitValues,
        @Nullable Boolean required,
        @Nullable RepositoryCustomPropertyValuesEditableBy valuesEditableBy) {
    public UpdateRepositoryCustomPropertyPayload {
        allowedValues = ListUtils.copy(allowedValues);
        requireNonNull(repositoryCustomPropertyId, "repositoryCustomPropertyId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("allowedValues", allowedValues)
                .value("clientMutationId", clientMutationId)
                .value("defaultValue", defaultValue)
                .value("description", description)
                .value("regex", regex)
                .value("repositoryCustomPropertyId", repositoryCustomPropertyId)
                .value("requireExplicitValues", requireExplicitValues)
                .value("required", required)
                .value("valuesEditableBy", valuesEditableBy, RepositoryCustomPropertyValuesEditableBy::value)
                .build();
    }
}
