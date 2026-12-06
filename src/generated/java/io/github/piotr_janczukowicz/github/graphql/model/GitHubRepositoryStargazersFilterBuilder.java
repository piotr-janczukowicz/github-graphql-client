package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryStargazersFilterBuilder {

    private GitHubStarOrder orderBy;

    private GitHubRepositoryStargazersFilterBuilder() {}

    public static GitHubRepositoryStargazersFilterBuilder builder() {
        return new GitHubRepositoryStargazersFilterBuilder();
    }

    public static GitHubRepositoryStargazersFilterBuilder builder(final GitHubRepositoryStargazersFilter from) {
        return new GitHubRepositoryStargazersFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubRepositoryStargazersFilterBuilder orderBy(final GitHubStarOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryStargazersFilter build() {
        return new GitHubRepositoryStargazersFilter(orderBy);
    }
}
