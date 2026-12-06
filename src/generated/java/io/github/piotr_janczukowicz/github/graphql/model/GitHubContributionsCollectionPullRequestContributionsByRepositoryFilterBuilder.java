package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder {

    private Boolean excludeFirst;
    private Boolean excludePopular;
    private Integer maxRepositories;

    private GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder() {}

    public static GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder builder() {
        return new GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder();
    }

    public static GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder builder(final GitHubContributionsCollectionPullRequestContributionsByRepositoryFilter from) {
        return new GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder()
                .excludeFirst(from.excludeFirst())
                .excludePopular(from.excludePopular())
                .maxRepositories(from.maxRepositories());
    }

    public GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder excludeFirst(final Boolean excludeFirst) {
        this.excludeFirst = excludeFirst;
        return this;
    }

    public GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder excludePopular(final Boolean excludePopular) {
        this.excludePopular = excludePopular;
        return this;
    }

    public GitHubContributionsCollectionPullRequestContributionsByRepositoryFilterBuilder maxRepositories(final Integer maxRepositories) {
        this.maxRepositories = maxRepositories;
        return this;
    }

    public GitHubContributionsCollectionPullRequestContributionsByRepositoryFilter build() {
        return new GitHubContributionsCollectionPullRequestContributionsByRepositoryFilter(excludeFirst, excludePopular, maxRepositories);
    }
}
