package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder {

    private Integer maxRepositories;

    private GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder() {}

    public static GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder builder() {
        return new GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder();
    }

    public static GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder builder(final GitHubContributionsCollectionCommitContributionsByRepositoryFilter from) {
        return new GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder()
                .maxRepositories(from.maxRepositories());
    }

    public GitHubContributionsCollectionCommitContributionsByRepositoryFilterBuilder maxRepositories(final Integer maxRepositories) {
        this.maxRepositories = maxRepositories;
        return this;
    }

    public GitHubContributionsCollectionCommitContributionsByRepositoryFilter build() {
        return new GitHubContributionsCollectionCommitContributionsByRepositoryFilter(maxRepositories);
    }
}
