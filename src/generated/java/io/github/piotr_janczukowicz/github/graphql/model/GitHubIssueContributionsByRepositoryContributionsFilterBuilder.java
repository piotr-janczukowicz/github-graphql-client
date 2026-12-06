package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueContributionsByRepositoryContributionsFilterBuilder {

    private GitHubContributionOrder orderBy;

    private GitHubIssueContributionsByRepositoryContributionsFilterBuilder() {}

    public static GitHubIssueContributionsByRepositoryContributionsFilterBuilder builder() {
        return new GitHubIssueContributionsByRepositoryContributionsFilterBuilder();
    }

    public static GitHubIssueContributionsByRepositoryContributionsFilterBuilder builder(final GitHubIssueContributionsByRepositoryContributionsFilter from) {
        return new GitHubIssueContributionsByRepositoryContributionsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubIssueContributionsByRepositoryContributionsFilterBuilder orderBy(final GitHubContributionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubIssueContributionsByRepositoryContributionsFilter build() {
        return new GitHubIssueContributionsByRepositoryContributionsFilter(orderBy);
    }
}
