package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder {

    private Boolean excludeFirst;
    private Boolean excludePopular;

    private GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder() {}

    public static GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder builder() {
        return new GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder();
    }

    public static GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder builder(final GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilter from) {
        return new GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder()
                .excludeFirst(from.excludeFirst())
                .excludePopular(from.excludePopular());
    }

    public GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder excludeFirst(final Boolean excludeFirst) {
        this.excludeFirst = excludeFirst;
        return this;
    }

    public GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilterBuilder excludePopular(final Boolean excludePopular) {
        this.excludePopular = excludePopular;
        return this;
    }

    public GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilter build() {
        return new GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilter(excludeFirst, excludePopular);
    }
}
