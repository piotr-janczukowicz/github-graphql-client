package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDiscussionReactionsFilterBuilder {

    private GitHubReactionContent content;
    private GitHubReactionOrder orderBy;

    private GitHubDiscussionReactionsFilterBuilder() {}

    public static GitHubDiscussionReactionsFilterBuilder builder() {
        return new GitHubDiscussionReactionsFilterBuilder();
    }

    public static GitHubDiscussionReactionsFilterBuilder builder(final GitHubDiscussionReactionsFilter from) {
        return new GitHubDiscussionReactionsFilterBuilder()
                .content(from.content())
                .orderBy(from.orderBy());
    }

    public GitHubDiscussionReactionsFilterBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubDiscussionReactionsFilterBuilder orderBy(final GitHubReactionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubDiscussionReactionsFilter build() {
        return new GitHubDiscussionReactionsFilter(content, orderBy);
    }
}
