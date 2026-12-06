package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder {

    private GitHubContributionOrder orderBy;

    private GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder() {}

    public static GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder builder() {
        return new GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder();
    }

    public static GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder builder(final GitHubPullRequestReviewContributionsByRepositoryContributionsFilter from) {
        return new GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubPullRequestReviewContributionsByRepositoryContributionsFilterBuilder orderBy(final GitHubContributionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubPullRequestReviewContributionsByRepositoryContributionsFilter build() {
        return new GitHubPullRequestReviewContributionsByRepositoryContributionsFilter(orderBy);
    }
}
