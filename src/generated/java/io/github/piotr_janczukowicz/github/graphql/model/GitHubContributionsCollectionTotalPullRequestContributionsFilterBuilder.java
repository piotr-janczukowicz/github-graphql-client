package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder {

    private Boolean excludeFirst;
    private Boolean excludePopular;

    private GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder() {}

    public static GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder builder() {
        return new GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder();
    }

    public static GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder builder(final GitHubContributionsCollectionTotalPullRequestContributionsFilter from) {
        return new GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder()
                .excludeFirst(from.excludeFirst())
                .excludePopular(from.excludePopular());
    }

    public GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder excludeFirst(final Boolean excludeFirst) {
        this.excludeFirst = excludeFirst;
        return this;
    }

    public GitHubContributionsCollectionTotalPullRequestContributionsFilterBuilder excludePopular(final Boolean excludePopular) {
        this.excludePopular = excludePopular;
        return this;
    }

    public GitHubContributionsCollectionTotalPullRequestContributionsFilter build() {
        return new GitHubContributionsCollectionTotalPullRequestContributionsFilter(excludeFirst, excludePopular);
    }
}
