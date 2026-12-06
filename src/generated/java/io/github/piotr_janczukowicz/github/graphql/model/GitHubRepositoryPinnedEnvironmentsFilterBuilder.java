package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryPinnedEnvironmentsFilterBuilder {

    private GitHubPinnedEnvironmentOrder orderBy;

    private GitHubRepositoryPinnedEnvironmentsFilterBuilder() {}

    public static GitHubRepositoryPinnedEnvironmentsFilterBuilder builder() {
        return new GitHubRepositoryPinnedEnvironmentsFilterBuilder();
    }

    public static GitHubRepositoryPinnedEnvironmentsFilterBuilder builder(final GitHubRepositoryPinnedEnvironmentsFilter from) {
        return new GitHubRepositoryPinnedEnvironmentsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubRepositoryPinnedEnvironmentsFilterBuilder orderBy(final GitHubPinnedEnvironmentOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryPinnedEnvironmentsFilter build() {
        return new GitHubRepositoryPinnedEnvironmentsFilter(orderBy);
    }
}
