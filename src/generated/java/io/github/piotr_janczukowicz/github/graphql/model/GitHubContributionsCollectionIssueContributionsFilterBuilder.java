package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionIssueContributionsFilterBuilder {

    private Boolean excludeFirst;
    private Boolean excludePopular;
    private GitHubContributionOrder orderBy;

    private GitHubContributionsCollectionIssueContributionsFilterBuilder() {}

    public static GitHubContributionsCollectionIssueContributionsFilterBuilder builder() {
        return new GitHubContributionsCollectionIssueContributionsFilterBuilder();
    }

    public static GitHubContributionsCollectionIssueContributionsFilterBuilder builder(final GitHubContributionsCollectionIssueContributionsFilter from) {
        return new GitHubContributionsCollectionIssueContributionsFilterBuilder()
                .excludeFirst(from.excludeFirst())
                .excludePopular(from.excludePopular())
                .orderBy(from.orderBy());
    }

    public GitHubContributionsCollectionIssueContributionsFilterBuilder excludeFirst(final Boolean excludeFirst) {
        this.excludeFirst = excludeFirst;
        return this;
    }

    public GitHubContributionsCollectionIssueContributionsFilterBuilder excludePopular(final Boolean excludePopular) {
        this.excludePopular = excludePopular;
        return this;
    }

    public GitHubContributionsCollectionIssueContributionsFilterBuilder orderBy(final GitHubContributionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubContributionsCollectionIssueContributionsFilter build() {
        return new GitHubContributionsCollectionIssueContributionsFilter(excludeFirst, excludePopular, orderBy);
    }
}
