package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder {

    private Boolean excludeFirst;
    private Boolean excludePopular;
    private Integer maxRepositories;

    private GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder() {}

    public static GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder builder() {
        return new GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder();
    }

    public static GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder builder(final GitHubContributionsCollectionIssueContributionsByRepositoryFilter from) {
        return new GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder()
                .excludeFirst(from.excludeFirst())
                .excludePopular(from.excludePopular())
                .maxRepositories(from.maxRepositories());
    }

    public GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder excludeFirst(final Boolean excludeFirst) {
        this.excludeFirst = excludeFirst;
        return this;
    }

    public GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder excludePopular(final Boolean excludePopular) {
        this.excludePopular = excludePopular;
        return this;
    }

    public GitHubContributionsCollectionIssueContributionsByRepositoryFilterBuilder maxRepositories(final Integer maxRepositories) {
        this.maxRepositories = maxRepositories;
        return this;
    }

    public GitHubContributionsCollectionIssueContributionsByRepositoryFilter build() {
        return new GitHubContributionsCollectionIssueContributionsByRepositoryFilter(excludeFirst, excludePopular, maxRepositories);
    }
}
