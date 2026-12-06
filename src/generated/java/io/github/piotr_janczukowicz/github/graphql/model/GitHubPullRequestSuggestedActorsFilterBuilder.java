package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestSuggestedActorsFilterBuilder {

    private String query;

    private GitHubPullRequestSuggestedActorsFilterBuilder() {}

    public static GitHubPullRequestSuggestedActorsFilterBuilder builder() {
        return new GitHubPullRequestSuggestedActorsFilterBuilder();
    }

    public static GitHubPullRequestSuggestedActorsFilterBuilder builder(final GitHubPullRequestSuggestedActorsFilter from) {
        return new GitHubPullRequestSuggestedActorsFilterBuilder()
                .query(from.query());
    }

    public GitHubPullRequestSuggestedActorsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubPullRequestSuggestedActorsFilter build() {
        return new GitHubPullRequestSuggestedActorsFilter(query);
    }
}
