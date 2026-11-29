package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateProjectV2FieldPayload(
        @Nullable String clientMutationId,
        ProjectV2CustomFieldType dataType,
        @Nullable ProjectV2IterationFieldConfigurationInput iterationConfiguration,
        @Nullable List<ProjectV2MultiSelectFieldOptionInput> multiSelectOptions,
        String name,
        String projectId,
        @Nullable List<ProjectV2SingleSelectFieldOptionInput> singleSelectOptions) {
    public CreateProjectV2FieldPayload {
        requireNonNull(dataType, "dataType");
        multiSelectOptions = ListUtils.copy(multiSelectOptions);
        requireNonNull(name, "name");
        requireNonNull(projectId, "projectId");
        singleSelectOptions = ListUtils.copy(singleSelectOptions);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("dataType", dataType, ProjectV2CustomFieldType::value)
                .value(
                        "iterationConfiguration",
                        iterationConfiguration,
                        ProjectV2IterationFieldConfigurationInput::toVariable)
                .values("multiSelectOptions", multiSelectOptions, ProjectV2MultiSelectFieldOptionInput::toVariable)
                .value("name", name)
                .value("projectId", projectId)
                .values("singleSelectOptions", singleSelectOptions, ProjectV2SingleSelectFieldOptionInput::toVariable)
                .build();
    }
}
