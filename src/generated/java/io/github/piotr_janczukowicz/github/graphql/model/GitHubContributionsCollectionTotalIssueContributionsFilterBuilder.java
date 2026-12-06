package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionTotalIssueContributionsFilterBuilder {

    private Boolean excludeFirst;
    private Boolean excludePopular;

    private GitHubContributionsCollectionTotalIssueContributionsFilterBuilder() {}

    public static GitHubContributionsCollectionTotalIssueContributionsFilterBuilder builder() {
        return new GitHubContributionsCollectionTotalIssueContributionsFilterBuilder();
    }

    public static GitHubContributionsCollectionTotalIssueContributionsFilterBuilder builder(final GitHubContributionsCollectionTotalIssueContributionsFilter from) {
        return new GitHubContributionsCollectionTotalIssueContributionsFilterBuilder()
                .excludeFirst(from.excludeFirst())
                .excludePopular(from.excludePopular());
    }

    public GitHubContributionsCollectionTotalIssueContributionsFilterBuilder excludeFirst(final Boolean excludeFirst) {
        this.excludeFirst = excludeFirst;
        return this;
    }

    public GitHubContributionsCollectionTotalIssueContributionsFilterBuilder excludePopular(final Boolean excludePopular) {
        this.excludePopular = excludePopular;
        return this;
    }

    public GitHubContributionsCollectionTotalIssueContributionsFilter build() {
        return new GitHubContributionsCollectionTotalIssueContributionsFilter(excludeFirst, excludePopular);
    }
}
