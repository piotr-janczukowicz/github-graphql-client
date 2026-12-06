package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubOrganizationPropertyConditionTargetInput(
        List<GitHubOrganizationPropertyTargetDefinitionInput> exclude,
        List<GitHubOrganizationPropertyTargetDefinitionInput> include) {
    public GitHubOrganizationPropertyConditionTargetInput {
        exclude = ListUtils.copyOf(exclude, "exclude");
        include = ListUtils.copyOf(include, "include");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("exclude", exclude, GitHubOrganizationPropertyTargetDefinitionInput::toVariable)
                .values("include", include, GitHubOrganizationPropertyTargetDefinitionInput::toVariable)
                .build();
    }
}
