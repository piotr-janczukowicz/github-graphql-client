package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestSuggestedReviewerActorsFilterBuilder {

    private String query;

    private GitHubPullRequestSuggestedReviewerActorsFilterBuilder() {}

    public static GitHubPullRequestSuggestedReviewerActorsFilterBuilder builder() {
        return new GitHubPullRequestSuggestedReviewerActorsFilterBuilder();
    }

    public static GitHubPullRequestSuggestedReviewerActorsFilterBuilder builder(final GitHubPullRequestSuggestedReviewerActorsFilter from) {
        return new GitHubPullRequestSuggestedReviewerActorsFilterBuilder()
                .query(from.query());
    }

    public GitHubPullRequestSuggestedReviewerActorsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubPullRequestSuggestedReviewerActorsFilter build() {
        return new GitHubPullRequestSuggestedReviewerActorsFilter(query);
    }
}
