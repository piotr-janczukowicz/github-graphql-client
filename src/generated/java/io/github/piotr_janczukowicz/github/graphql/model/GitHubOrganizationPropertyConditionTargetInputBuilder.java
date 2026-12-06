package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationPropertyConditionTargetInputBuilder {

    private List<GitHubOrganizationPropertyTargetDefinitionInput> exclude;
    private List<GitHubOrganizationPropertyTargetDefinitionInput> include;

    private GitHubOrganizationPropertyConditionTargetInputBuilder() {}

    public static GitHubOrganizationPropertyConditionTargetInputBuilder builder() {
        return new GitHubOrganizationPropertyConditionTargetInputBuilder();
    }

    public static GitHubOrganizationPropertyConditionTargetInputBuilder builder(final GitHubOrganizationPropertyConditionTargetInput from) {
        return new GitHubOrganizationPropertyConditionTargetInputBuilder()
                .exclude(from.exclude())
                .include(from.include());
    }

    public GitHubOrganizationPropertyConditionTargetInputBuilder exclude(final List<GitHubOrganizationPropertyTargetDefinitionInput> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitHubOrganizationPropertyConditionTargetInputBuilder include(final List<GitHubOrganizationPropertyTargetDefinitionInput> include) {
        this.include = include;
        return this;
    }

    public GitHubOrganizationPropertyConditionTargetInput build() {
        return new GitHubOrganizationPropertyConditionTargetInput(exclude, include);
    }
}
