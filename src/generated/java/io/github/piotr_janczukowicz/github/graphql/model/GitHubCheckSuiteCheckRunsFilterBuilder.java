package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckSuiteCheckRunsFilterBuilder {

    private GitHubCheckRunFilter filterBy;

    private GitHubCheckSuiteCheckRunsFilterBuilder() {}

    public static GitHubCheckSuiteCheckRunsFilterBuilder builder() {
        return new GitHubCheckSuiteCheckRunsFilterBuilder();
    }

    public static GitHubCheckSuiteCheckRunsFilterBuilder builder(final GitHubCheckSuiteCheckRunsFilter from) {
        return new GitHubCheckSuiteCheckRunsFilterBuilder()
                .filterBy(from.filterBy());
    }

    public GitHubCheckSuiteCheckRunsFilterBuilder filterBy(final GitHubCheckRunFilter filterBy) {
        this.filterBy = filterBy;
        return this;
    }

    public GitHubCheckSuiteCheckRunsFilter build() {
        return new GitHubCheckSuiteCheckRunsFilter(filterBy);
    }
}
