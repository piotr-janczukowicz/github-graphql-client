package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryRuleConditionsInput(
        @Nullable GitHubOrganizationPropertyConditionTargetInput organizationProperty,
        @Nullable GitHubRefNameConditionTargetInput refName,
        @Nullable GitHubRepositoryIdConditionTargetInput repositoryId,
        @Nullable GitHubRepositoryNameConditionTargetInput repositoryName,
        @Nullable GitHubRepositoryPropertyConditionTargetInput repositoryProperty) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value(
                        "organizationProperty",
                        organizationProperty,
                        GitHubOrganizationPropertyConditionTargetInput::toVariable)
                .value("refName", refName, GitHubRefNameConditionTargetInput::toVariable)
                .value("repositoryId", repositoryId, GitHubRepositoryIdConditionTargetInput::toVariable)
                .value("repositoryName", repositoryName, GitHubRepositoryNameConditionTargetInput::toVariable)
                .value(
                        "repositoryProperty",
                        repositoryProperty,
                        GitHubRepositoryPropertyConditionTargetInput::toVariable)
                .build();
    }
}
