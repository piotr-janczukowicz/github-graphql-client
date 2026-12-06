package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubStarrableStargazersFilterBuilder {

    private GitHubStarOrder orderBy;

    private GitHubStarrableStargazersFilterBuilder() {}

    public static GitHubStarrableStargazersFilterBuilder builder() {
        return new GitHubStarrableStargazersFilterBuilder();
    }

    public static GitHubStarrableStargazersFilterBuilder builder(final GitHubStarrableStargazersFilter from) {
        return new GitHubStarrableStargazersFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubStarrableStargazersFilterBuilder orderBy(final GitHubStarOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubStarrableStargazersFilter build() {
        return new GitHubStarrableStargazersFilter(orderBy);
    }
}
