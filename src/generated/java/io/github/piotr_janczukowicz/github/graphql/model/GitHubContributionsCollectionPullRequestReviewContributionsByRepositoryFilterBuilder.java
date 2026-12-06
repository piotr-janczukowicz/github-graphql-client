package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder {

    private Integer maxRepositories;

    private GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder() {}

    public static GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder builder() {
        return new GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder();
    }

    public static GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder builder(final GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilter from) {
        return new GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder()
                .maxRepositories(from.maxRepositories());
    }

    public GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilterBuilder maxRepositories(final Integer maxRepositories) {
        this.maxRepositories = maxRepositories;
        return this;
    }

    public GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilter build() {
        return new GitHubContributionsCollectionPullRequestReviewContributionsByRepositoryFilter(maxRepositories);
    }
}
