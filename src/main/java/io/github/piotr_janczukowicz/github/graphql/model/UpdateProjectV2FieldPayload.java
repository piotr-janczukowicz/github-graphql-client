package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateProjectV2FieldPayload(
        @Nullable String clientMutationId,
        String fieldId,
        @Nullable ProjectV2IterationFieldConfigurationInput iterationConfiguration,
        @Nullable List<ProjectV2MultiSelectFieldOptionInput> multiSelectOptions,
        @Nullable String name,
        @Nullable List<ProjectV2SingleSelectFieldOptionInput> singleSelectOptions) {
    public UpdateProjectV2FieldPayload {
        requireNonNull(fieldId, "fieldId");
        multiSelectOptions = ListUtils.copy(multiSelectOptions);
        singleSelectOptions = ListUtils.copy(singleSelectOptions);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("fieldId", fieldId)
                .value(
                        "iterationConfiguration",
                        iterationConfiguration,
                        ProjectV2IterationFieldConfigurationInput::toVariable)
                .values("multiSelectOptions", multiSelectOptions, ProjectV2MultiSelectFieldOptionInput::toVariable)
                .value("name", name)
                .values("singleSelectOptions", singleSelectOptions, ProjectV2SingleSelectFieldOptionInput::toVariable)
                .build();
    }
}
