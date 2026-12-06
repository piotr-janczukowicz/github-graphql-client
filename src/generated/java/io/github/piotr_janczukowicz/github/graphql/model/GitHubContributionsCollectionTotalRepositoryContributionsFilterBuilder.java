package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder {

    private Boolean excludeFirst;

    private GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder() {}

    public static GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder builder() {
        return new GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder();
    }

    public static GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder builder(final GitHubContributionsCollectionTotalRepositoryContributionsFilter from) {
        return new GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder()
                .excludeFirst(from.excludeFirst());
    }

    public GitHubContributionsCollectionTotalRepositoryContributionsFilterBuilder excludeFirst(final Boolean excludeFirst) {
        this.excludeFirst = excludeFirst;
        return this;
    }

    public GitHubContributionsCollectionTotalRepositoryContributionsFilter build() {
        return new GitHubContributionsCollectionTotalRepositoryContributionsFilter(excludeFirst);
    }
}
