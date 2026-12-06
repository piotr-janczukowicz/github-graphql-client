package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitCheckSuitesFilterBuilder {

    private GitHubCheckSuiteFilter filterBy;

    private GitHubCommitCheckSuitesFilterBuilder() {}

    public static GitHubCommitCheckSuitesFilterBuilder builder() {
        return new GitHubCommitCheckSuitesFilterBuilder();
    }

    public static GitHubCommitCheckSuitesFilterBuilder builder(final GitHubCommitCheckSuitesFilter from) {
        return new GitHubCommitCheckSuitesFilterBuilder()
                .filterBy(from.filterBy());
    }

    public GitHubCommitCheckSuitesFilterBuilder filterBy(final GitHubCheckSuiteFilter filterBy) {
        this.filterBy = filterBy;
        return this;
    }

    public GitHubCommitCheckSuitesFilter build() {
        return new GitHubCommitCheckSuitesFilter(filterBy);
    }
}
