package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAssignableSuggestedActorsFilterBuilder {

    private String query;

    private GitHubAssignableSuggestedActorsFilterBuilder() {}

    public static GitHubAssignableSuggestedActorsFilterBuilder builder() {
        return new GitHubAssignableSuggestedActorsFilterBuilder();
    }

    public static GitHubAssignableSuggestedActorsFilterBuilder builder(final GitHubAssignableSuggestedActorsFilter from) {
        return new GitHubAssignableSuggestedActorsFilterBuilder()
                .query(from.query());
    }

    public GitHubAssignableSuggestedActorsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubAssignableSuggestedActorsFilter build() {
        return new GitHubAssignableSuggestedActorsFilter(query);
    }
}
