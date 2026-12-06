package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestContributionsByRepositoryContributionsFilterBuilder {

    private GitHubContributionOrder orderBy;

    private GitHubPullRequestContributionsByRepositoryContributionsFilterBuilder() {}

    public static GitHubPullRequestContributionsByRepositoryContributionsFilterBuilder builder() {
        return new GitHubPullRequestContributionsByRepositoryContributionsFilterBuilder();
    }

    public static GitHubPullRequestContributionsByRepositoryContributionsFilterBuilder builder(final GitHubPullRequestContributionsByRepositoryContributionsFilter from) {
        return new GitHubPullRequestContributionsByRepositoryContributionsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubPullRequestContributionsByRepositoryContributionsFilterBuilder orderBy(final GitHubContributionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubPullRequestContributionsByRepositoryContributionsFilter build() {
        return new GitHubPullRequestContributionsByRepositoryContributionsFilter(orderBy);
    }
}
