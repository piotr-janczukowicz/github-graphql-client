package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitAssociatedPullRequestsFilterBuilder {

    private GitHubPullRequestOrder orderBy;

    private GitHubCommitAssociatedPullRequestsFilterBuilder() {}

    public static GitHubCommitAssociatedPullRequestsFilterBuilder builder() {
        return new GitHubCommitAssociatedPullRequestsFilterBuilder();
    }

    public static GitHubCommitAssociatedPullRequestsFilterBuilder builder(final GitHubCommitAssociatedPullRequestsFilter from) {
        return new GitHubCommitAssociatedPullRequestsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubCommitAssociatedPullRequestsFilterBuilder orderBy(final GitHubPullRequestOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubCommitAssociatedPullRequestsFilter build() {
        return new GitHubCommitAssociatedPullRequestsFilter(orderBy);
    }
}
