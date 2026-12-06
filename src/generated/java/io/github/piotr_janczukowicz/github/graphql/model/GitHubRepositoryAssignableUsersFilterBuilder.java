package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryAssignableUsersFilterBuilder {

    private String query;

    private GitHubRepositoryAssignableUsersFilterBuilder() {}

    public static GitHubRepositoryAssignableUsersFilterBuilder builder() {
        return new GitHubRepositoryAssignableUsersFilterBuilder();
    }

    public static GitHubRepositoryAssignableUsersFilterBuilder builder(final GitHubRepositoryAssignableUsersFilter from) {
        return new GitHubRepositoryAssignableUsersFilterBuilder()
                .query(from.query());
    }

    public GitHubRepositoryAssignableUsersFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubRepositoryAssignableUsersFilter build() {
        return new GitHubRepositoryAssignableUsersFilter(query);
    }
}
