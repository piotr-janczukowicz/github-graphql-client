package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2RepositoriesFilterBuilder {

    private GitHubRepositoryOrder orderBy;

    private GitHubProjectV2RepositoriesFilterBuilder() {}

    public static GitHubProjectV2RepositoriesFilterBuilder builder() {
        return new GitHubProjectV2RepositoriesFilterBuilder();
    }

    public static GitHubProjectV2RepositoriesFilterBuilder builder(final GitHubProjectV2RepositoriesFilter from) {
        return new GitHubProjectV2RepositoriesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2RepositoriesFilterBuilder orderBy(final GitHubRepositoryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2RepositoriesFilter build() {
        return new GitHubProjectV2RepositoriesFilter(orderBy);
    }
}
