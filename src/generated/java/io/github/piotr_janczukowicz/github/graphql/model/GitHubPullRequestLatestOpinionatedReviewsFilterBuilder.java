package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestLatestOpinionatedReviewsFilterBuilder {

    private Boolean writersOnly;

    private GitHubPullRequestLatestOpinionatedReviewsFilterBuilder() {}

    public static GitHubPullRequestLatestOpinionatedReviewsFilterBuilder builder() {
        return new GitHubPullRequestLatestOpinionatedReviewsFilterBuilder();
    }

    public static GitHubPullRequestLatestOpinionatedReviewsFilterBuilder builder(final GitHubPullRequestLatestOpinionatedReviewsFilter from) {
        return new GitHubPullRequestLatestOpinionatedReviewsFilterBuilder()
                .writersOnly(from.writersOnly());
    }

    public GitHubPullRequestLatestOpinionatedReviewsFilterBuilder writersOnly(final Boolean writersOnly) {
        this.writersOnly = writersOnly;
        return this;
    }

    public GitHubPullRequestLatestOpinionatedReviewsFilter build() {
        return new GitHubPullRequestLatestOpinionatedReviewsFilter(writersOnly);
    }
}
