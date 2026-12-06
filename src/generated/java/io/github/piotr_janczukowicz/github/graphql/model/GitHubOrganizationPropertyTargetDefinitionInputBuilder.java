package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationPropertyTargetDefinitionInputBuilder {

    private String name;
    private List<String> propertyValues;

    private GitHubOrganizationPropertyTargetDefinitionInputBuilder() {}

    public static GitHubOrganizationPropertyTargetDefinitionInputBuilder builder() {
        return new GitHubOrganizationPropertyTargetDefinitionInputBuilder();
    }

    public static GitHubOrganizationPropertyTargetDefinitionInputBuilder builder(final GitHubOrganizationPropertyTargetDefinitionInput from) {
        return new GitHubOrganizationPropertyTargetDefinitionInputBuilder()
                .name(from.name())
                .propertyValues(from.propertyValues());
    }

    public GitHubOrganizationPropertyTargetDefinitionInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubOrganizationPropertyTargetDefinitionInputBuilder propertyValues(final List<String> propertyValues) {
        this.propertyValues = propertyValues;
        return this;
    }

    public GitHubOrganizationPropertyTargetDefinitionInput build() {
        return new GitHubOrganizationPropertyTargetDefinitionInput(name, propertyValues);
    }
}
