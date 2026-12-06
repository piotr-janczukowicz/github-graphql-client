package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositorySuggestedActorsFilterBuilder {

    private String loginNames;
    private String query;

    private GitHubRepositorySuggestedActorsFilterBuilder() {}

    public static GitHubRepositorySuggestedActorsFilterBuilder builder() {
        return new GitHubRepositorySuggestedActorsFilterBuilder();
    }

    public static GitHubRepositorySuggestedActorsFilterBuilder builder(final GitHubRepositorySuggestedActorsFilter from) {
        return new GitHubRepositorySuggestedActorsFilterBuilder()
                .loginNames(from.loginNames())
                .query(from.query());
    }

    public GitHubRepositorySuggestedActorsFilterBuilder loginNames(final String loginNames) {
        this.loginNames = loginNames;
        return this;
    }

    public GitHubRepositorySuggestedActorsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubRepositorySuggestedActorsFilter build() {
        return new GitHubRepositorySuggestedActorsFilter(loginNames, query);
    }
}
