package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitContributionsByRepositoryContributionsFilterBuilder {

    private GitHubCommitContributionOrder orderBy;

    private GitHubCommitContributionsByRepositoryContributionsFilterBuilder() {}

    public static GitHubCommitContributionsByRepositoryContributionsFilterBuilder builder() {
        return new GitHubCommitContributionsByRepositoryContributionsFilterBuilder();
    }

    public static GitHubCommitContributionsByRepositoryContributionsFilterBuilder builder(final GitHubCommitContributionsByRepositoryContributionsFilter from) {
        return new GitHubCommitContributionsByRepositoryContributionsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubCommitContributionsByRepositoryContributionsFilterBuilder orderBy(final GitHubCommitContributionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubCommitContributionsByRepositoryContributionsFilter build() {
        return new GitHubCommitContributionsByRepositoryContributionsFilter(orderBy);
    }
}
