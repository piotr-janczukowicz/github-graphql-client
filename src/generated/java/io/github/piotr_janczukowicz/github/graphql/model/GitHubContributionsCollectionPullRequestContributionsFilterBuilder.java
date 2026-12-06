package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionPullRequestContributionsFilterBuilder {

    private Boolean excludeFirst;
    private Boolean excludePopular;
    private GitHubContributionOrder orderBy;

    private GitHubContributionsCollectionPullRequestContributionsFilterBuilder() {}

    public static GitHubContributionsCollectionPullRequestContributionsFilterBuilder builder() {
        return new GitHubContributionsCollectionPullRequestContributionsFilterBuilder();
    }

    public static GitHubContributionsCollectionPullRequestContributionsFilterBuilder builder(final GitHubContributionsCollectionPullRequestContributionsFilter from) {
        return new GitHubContributionsCollectionPullRequestContributionsFilterBuilder()
                .excludeFirst(from.excludeFirst())
                .excludePopular(from.excludePopular())
                .orderBy(from.orderBy());
    }

    public GitHubContributionsCollectionPullRequestContributionsFilterBuilder excludeFirst(final Boolean excludeFirst) {
        this.excludeFirst = excludeFirst;
        return this;
    }

    public GitHubContributionsCollectionPullRequestContributionsFilterBuilder excludePopular(final Boolean excludePopular) {
        this.excludePopular = excludePopular;
        return this;
    }

    public GitHubContributionsCollectionPullRequestContributionsFilterBuilder orderBy(final GitHubContributionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubContributionsCollectionPullRequestContributionsFilter build() {
        return new GitHubContributionsCollectionPullRequestContributionsFilter(excludeFirst, excludePopular, orderBy);
    }
}
