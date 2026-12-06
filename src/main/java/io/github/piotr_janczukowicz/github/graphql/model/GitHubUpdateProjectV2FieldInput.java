package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateProjectV2FieldInput(
        @Nullable String clientMutationId,
        String fieldId,
        @Nullable GitHubProjectV2IterationFieldConfigurationInput iterationConfiguration,
        @Nullable List<GitHubProjectV2MultiSelectFieldOptionInput> multiSelectOptions,
        @Nullable String name,
        @Nullable List<GitHubProjectV2SingleSelectFieldOptionInput> singleSelectOptions) {
    public GitHubUpdateProjectV2FieldInput {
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
                        GitHubProjectV2IterationFieldConfigurationInput::toVariable)
                .values(
                        "multiSelectOptions",
                        multiSelectOptions,
                        GitHubProjectV2MultiSelectFieldOptionInput::toVariable)
                .value("name", name)
                .values(
                        "singleSelectOptions",
                        singleSelectOptions,
                        GitHubProjectV2SingleSelectFieldOptionInput::toVariable)
                .build();
    }
}
