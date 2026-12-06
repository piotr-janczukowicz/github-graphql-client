package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGistStargazersFilterBuilder {

    private GitHubStarOrder orderBy;

    private GitHubGistStargazersFilterBuilder() {}

    public static GitHubGistStargazersFilterBuilder builder() {
        return new GitHubGistStargazersFilterBuilder();
    }

    public static GitHubGistStargazersFilterBuilder builder(final GitHubGistStargazersFilter from) {
        return new GitHubGistStargazersFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubGistStargazersFilterBuilder orderBy(final GitHubStarOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubGistStargazersFilter build() {
        return new GitHubGistStargazersFilter(orderBy);
    }
}
