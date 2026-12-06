package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateProjectV2FieldInput(
        @Nullable String clientMutationId,
        GitHubProjectV2CustomFieldType dataType,
        @Nullable GitHubProjectV2IterationFieldConfigurationInput iterationConfiguration,
        @Nullable List<GitHubProjectV2MultiSelectFieldOptionInput> multiSelectOptions,
        String name,
        String projectId,
        @Nullable List<GitHubProjectV2SingleSelectFieldOptionInput> singleSelectOptions) {
    public GitHubCreateProjectV2FieldInput {
        requireNonNull(dataType, "dataType");
        multiSelectOptions = ListUtils.copy(multiSelectOptions);
        requireNonNull(name, "name");
        requireNonNull(projectId, "projectId");
        singleSelectOptions = ListUtils.copy(singleSelectOptions);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("dataType", dataType, GitHubProjectV2CustomFieldType::value)
                .value(
                        "iterationConfiguration",
                        iterationConfiguration,
                        GitHubProjectV2IterationFieldConfigurationInput::toVariable)
                .values(
                        "multiSelectOptions",
                        multiSelectOptions,
                        GitHubProjectV2MultiSelectFieldOptionInput::toVariable)
                .value("name", name)
                .value("projectId", projectId)
                .values(
                        "singleSelectOptions",
                        singleSelectOptions,
                        GitHubProjectV2SingleSelectFieldOptionInput::toVariable)
                .build();
    }
}
