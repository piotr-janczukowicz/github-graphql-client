package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubStartOrganizationMigrationInputBuilder {

    private String clientMutationId;
    private String sourceAccessToken;
    private String sourceOrgUrl;
    private String targetEnterpriseId;
    private String targetOrgName;

    private GitHubStartOrganizationMigrationInputBuilder() {}

    public static GitHubStartOrganizationMigrationInputBuilder builder() {
        return new GitHubStartOrganizationMigrationInputBuilder();
    }

    public static GitHubStartOrganizationMigrationInputBuilder builder(final GitHubStartOrganizationMigrationInput from) {
        return new GitHubStartOrganizationMigrationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .sourceAccessToken(from.sourceAccessToken())
                .sourceOrgUrl(from.sourceOrgUrl())
                .targetEnterpriseId(from.targetEnterpriseId())
                .targetOrgName(from.targetOrgName());
    }

    public GitHubStartOrganizationMigrationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubStartOrganizationMigrationInputBuilder sourceAccessToken(final String sourceAccessToken) {
        this.sourceAccessToken = sourceAccessToken;
        return this;
    }

    public GitHubStartOrganizationMigrationInputBuilder sourceOrgUrl(final String sourceOrgUrl) {
        this.sourceOrgUrl = sourceOrgUrl;
        return this;
    }

    public GitHubStartOrganizationMigrationInputBuilder targetEnterpriseId(final String targetEnterpriseId) {
        this.targetEnterpriseId = targetEnterpriseId;
        return this;
    }

    public GitHubStartOrganizationMigrationInputBuilder targetOrgName(final String targetOrgName) {
        this.targetOrgName = targetOrgName;
        return this;
    }

    public GitHubStartOrganizationMigrationInput build() {
        return new GitHubStartOrganizationMigrationInput(clientMutationId, sourceAccessToken, sourceOrgUrl, targetEnterpriseId, targetOrgName);
    }
}
