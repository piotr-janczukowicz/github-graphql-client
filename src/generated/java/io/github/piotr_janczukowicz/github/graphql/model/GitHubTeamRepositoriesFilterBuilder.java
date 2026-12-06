package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamRepositoriesFilterBuilder {

    private GitHubTeamRepositoryOrder orderBy;
    private String query;

    private GitHubTeamRepositoriesFilterBuilder() {}

    public static GitHubTeamRepositoriesFilterBuilder builder() {
        return new GitHubTeamRepositoriesFilterBuilder();
    }

    public static GitHubTeamRepositoriesFilterBuilder builder(final GitHubTeamRepositoriesFilter from) {
        return new GitHubTeamRepositoriesFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubTeamRepositoriesFilterBuilder orderBy(final GitHubTeamRepositoryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubTeamRepositoriesFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubTeamRepositoriesFilter build() {
        return new GitHubTeamRepositoriesFilter(orderBy, query);
    }
}
