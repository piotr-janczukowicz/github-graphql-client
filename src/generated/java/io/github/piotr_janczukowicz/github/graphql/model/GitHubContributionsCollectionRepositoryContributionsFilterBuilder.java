package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionRepositoryContributionsFilterBuilder {

    private Boolean excludeFirst;
    private GitHubContributionOrder orderBy;

    private GitHubContributionsCollectionRepositoryContributionsFilterBuilder() {}

    public static GitHubContributionsCollectionRepositoryContributionsFilterBuilder builder() {
        return new GitHubContributionsCollectionRepositoryContributionsFilterBuilder();
    }

    public static GitHubContributionsCollectionRepositoryContributionsFilterBuilder builder(final GitHubContributionsCollectionRepositoryContributionsFilter from) {
        return new GitHubContributionsCollectionRepositoryContributionsFilterBuilder()
                .excludeFirst(from.excludeFirst())
                .orderBy(from.orderBy());
    }

    public GitHubContributionsCollectionRepositoryContributionsFilterBuilder excludeFirst(final Boolean excludeFirst) {
        this.excludeFirst = excludeFirst;
        return this;
    }

    public GitHubContributionsCollectionRepositoryContributionsFilterBuilder orderBy(final GitHubContributionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubContributionsCollectionRepositoryContributionsFilter build() {
        return new GitHubContributionsCollectionRepositoryContributionsFilter(excludeFirst, orderBy);
    }
}
