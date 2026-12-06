package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder {

    private GitHubContributionOrder orderBy;

    private GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder() {}

    public static GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder builder() {
        return new GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder();
    }

    public static GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder builder(final GitHubContributionsCollectionPullRequestReviewContributionsFilter from) {
        return new GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubContributionsCollectionPullRequestReviewContributionsFilterBuilder orderBy(final GitHubContributionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubContributionsCollectionPullRequestReviewContributionsFilter build() {
        return new GitHubContributionsCollectionPullRequestReviewContributionsFilter(orderBy);
    }
}
