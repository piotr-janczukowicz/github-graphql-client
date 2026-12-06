package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTopicStargazersFilterBuilder {

    private GitHubStarOrder orderBy;

    private GitHubTopicStargazersFilterBuilder() {}

    public static GitHubTopicStargazersFilterBuilder builder() {
        return new GitHubTopicStargazersFilterBuilder();
    }

    public static GitHubTopicStargazersFilterBuilder builder(final GitHubTopicStargazersFilter from) {
        return new GitHubTopicStargazersFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubTopicStargazersFilterBuilder orderBy(final GitHubStarOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubTopicStargazersFilter build() {
        return new GitHubTopicStargazersFilter(orderBy);
    }
}
