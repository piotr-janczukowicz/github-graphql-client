package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationRepositoryMigrationsFilterBuilder {

    private GitHubRepositoryMigrationOrder orderBy;
    private String repositoryName;
    private GitHubMigrationState state;

    private GitHubOrganizationRepositoryMigrationsFilterBuilder() {}

    public static GitHubOrganizationRepositoryMigrationsFilterBuilder builder() {
        return new GitHubOrganizationRepositoryMigrationsFilterBuilder();
    }

    public static GitHubOrganizationRepositoryMigrationsFilterBuilder builder(final GitHubOrganizationRepositoryMigrationsFilter from) {
        return new GitHubOrganizationRepositoryMigrationsFilterBuilder()
                .orderBy(from.orderBy())
                .repositoryName(from.repositoryName())
                .state(from.state());
    }

    public GitHubOrganizationRepositoryMigrationsFilterBuilder orderBy(final GitHubRepositoryMigrationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationRepositoryMigrationsFilterBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubOrganizationRepositoryMigrationsFilterBuilder state(final GitHubMigrationState state) {
        this.state = state;
        return this;
    }

    public GitHubOrganizationRepositoryMigrationsFilter build() {
        return new GitHubOrganizationRepositoryMigrationsFilter(orderBy, repositoryName, state);
    }
}
