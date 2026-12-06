package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDiscussionCommentReactionsFilterBuilder {

    private GitHubReactionContent content;
    private GitHubReactionOrder orderBy;

    private GitHubDiscussionCommentReactionsFilterBuilder() {}

    public static GitHubDiscussionCommentReactionsFilterBuilder builder() {
        return new GitHubDiscussionCommentReactionsFilterBuilder();
    }

    public static GitHubDiscussionCommentReactionsFilterBuilder builder(final GitHubDiscussionCommentReactionsFilter from) {
        return new GitHubDiscussionCommentReactionsFilterBuilder()
                .content(from.content())
                .orderBy(from.orderBy());
    }

    public GitHubDiscussionCommentReactionsFilterBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubDiscussionCommentReactionsFilterBuilder orderBy(final GitHubReactionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubDiscussionCommentReactionsFilter build() {
        return new GitHubDiscussionCommentReactionsFilter(content, orderBy);
    }
}
