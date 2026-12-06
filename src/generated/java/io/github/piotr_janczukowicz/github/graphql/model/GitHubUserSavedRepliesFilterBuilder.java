package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserSavedRepliesFilterBuilder {

    private GitHubSavedReplyOrder orderBy;

    private GitHubUserSavedRepliesFilterBuilder() {}

    public static GitHubUserSavedRepliesFilterBuilder builder() {
        return new GitHubUserSavedRepliesFilterBuilder();
    }

    public static GitHubUserSavedRepliesFilterBuilder builder(final GitHubUserSavedRepliesFilter from) {
        return new GitHubUserSavedRepliesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubUserSavedRepliesFilterBuilder orderBy(final GitHubSavedReplyOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserSavedRepliesFilter build() {
        return new GitHubUserSavedRepliesFilter(orderBy);
    }
}
