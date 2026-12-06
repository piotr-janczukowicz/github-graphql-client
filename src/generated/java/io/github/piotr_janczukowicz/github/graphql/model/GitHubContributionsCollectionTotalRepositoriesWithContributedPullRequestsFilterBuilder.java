package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder {

    private Boolean excludeFirst;
    private Boolean excludePopular;

    private GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder() {}

    public static GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder builder() {
        return new GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder();
    }

    public static GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder builder(final GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter from) {
        return new GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder()
                .excludeFirst(from.excludeFirst())
                .excludePopular(from.excludePopular());
    }

    public GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder excludeFirst(final Boolean excludeFirst) {
        this.excludeFirst = excludeFirst;
        return this;
    }

    public GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilterBuilder excludePopular(final Boolean excludePopular) {
        this.excludePopular = excludePopular;
        return this;
    }

    public GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter build() {
        return new GitHubContributionsCollectionTotalRepositoriesWithContributedPullRequestsFilter(excludeFirst, excludePopular);
    }
}
