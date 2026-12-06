package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleConditionsInputBuilder {

    private GitHubOrganizationPropertyConditionTargetInput organizationProperty;
    private GitHubRefNameConditionTargetInput refName;
    private GitHubRepositoryIdConditionTargetInput repositoryId;
    private GitHubRepositoryNameConditionTargetInput repositoryName;
    private GitHubRepositoryPropertyConditionTargetInput repositoryProperty;

    private GitHubRepositoryRuleConditionsInputBuilder() {}

    public static GitHubRepositoryRuleConditionsInputBuilder builder() {
        return new GitHubRepositoryRuleConditionsInputBuilder();
    }

    public static GitHubRepositoryRuleConditionsInputBuilder builder(final GitHubRepositoryRuleConditionsInput from) {
        return new GitHubRepositoryRuleConditionsInputBuilder()
                .organizationProperty(from.organizationProperty())
                .refName(from.refName())
                .repositoryId(from.repositoryId())
                .repositoryName(from.repositoryName())
                .repositoryProperty(from.repositoryProperty());
    }

    public GitHubRepositoryRuleConditionsInputBuilder organizationProperty(final GitHubOrganizationPropertyConditionTargetInput organizationProperty) {
        this.organizationProperty = organizationProperty;
        return this;
    }

    public GitHubRepositoryRuleConditionsInputBuilder refName(final GitHubRefNameConditionTargetInput refName) {
        this.refName = refName;
        return this;
    }

    public GitHubRepositoryRuleConditionsInputBuilder repositoryId(final GitHubRepositoryIdConditionTargetInput repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubRepositoryRuleConditionsInputBuilder repositoryName(final GitHubRepositoryNameConditionTargetInput repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubRepositoryRuleConditionsInputBuilder repositoryProperty(final GitHubRepositoryPropertyConditionTargetInput repositoryProperty) {
        this.repositoryProperty = repositoryProperty;
        return this;
    }

    public GitHubRepositoryRuleConditionsInput build() {
        return new GitHubRepositoryRuleConditionsInput(organizationProperty, refName, repositoryId, repositoryName, repositoryProperty);
    }
}
