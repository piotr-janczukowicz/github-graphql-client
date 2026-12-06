package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommitCommentReactionsFilterBuilder {

    private GitHubReactionContent content;
    private GitHubReactionOrder orderBy;

    private GitHubCommitCommentReactionsFilterBuilder() {}

    public static GitHubCommitCommentReactionsFilterBuilder builder() {
        return new GitHubCommitCommentReactionsFilterBuilder();
    }

    public static GitHubCommitCommentReactionsFilterBuilder builder(final GitHubCommitCommentReactionsFilter from) {
        return new GitHubCommitCommentReactionsFilterBuilder()
                .content(from.content())
                .orderBy(from.orderBy());
    }

    public GitHubCommitCommentReactionsFilterBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubCommitCommentReactionsFilterBuilder orderBy(final GitHubReactionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubCommitCommentReactionsFilter build() {
        return new GitHubCommitCommentReactionsFilter(content, orderBy);
    }
}
