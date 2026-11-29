package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RepositoryRuleConditionsInput(
        @Nullable OrganizationPropertyConditionTargetInput organizationProperty,
        @Nullable RefNameConditionTargetInput refName,
        @Nullable RepositoryIdConditionTargetInput repositoryId,
        @Nullable RepositoryNameConditionTargetInput repositoryName,
        @Nullable RepositoryPropertyConditionTargetInput repositoryProperty) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value(
                        "organizationProperty",
                        organizationProperty,
                        OrganizationPropertyConditionTargetInput::toVariable)
                .value("refName", refName, RefNameConditionTargetInput::toVariable)
                .value("repositoryId", repositoryId, RepositoryIdConditionTargetInput::toVariable)
                .value("repositoryName", repositoryName, RepositoryNameConditionTargetInput::toVariable)
                .value("repositoryProperty", repositoryProperty, RepositoryPropertyConditionTargetInput::toVariable)
                .build();
    }
}
