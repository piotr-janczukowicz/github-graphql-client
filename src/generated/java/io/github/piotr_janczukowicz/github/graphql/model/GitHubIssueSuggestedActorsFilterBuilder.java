package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueSuggestedActorsFilterBuilder {

    private String query;

    private GitHubIssueSuggestedActorsFilterBuilder() {}

    public static GitHubIssueSuggestedActorsFilterBuilder builder() {
        return new GitHubIssueSuggestedActorsFilterBuilder();
    }

    public static GitHubIssueSuggestedActorsFilterBuilder builder(final GitHubIssueSuggestedActorsFilter from) {
        return new GitHubIssueSuggestedActorsFilterBuilder()
                .query(from.query());
    }

    public GitHubIssueSuggestedActorsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubIssueSuggestedActorsFilter build() {
        return new GitHubIssueSuggestedActorsFilter(query);
    }
}
