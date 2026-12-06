package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueCommentReactionsFilterBuilder {

    private GitHubReactionContent content;
    private GitHubReactionOrder orderBy;

    private GitHubIssueCommentReactionsFilterBuilder() {}

    public static GitHubIssueCommentReactionsFilterBuilder builder() {
        return new GitHubIssueCommentReactionsFilterBuilder();
    }

    public static GitHubIssueCommentReactionsFilterBuilder builder(final GitHubIssueCommentReactionsFilter from) {
        return new GitHubIssueCommentReactionsFilterBuilder()
                .content(from.content())
                .orderBy(from.orderBy());
    }

    public GitHubIssueCommentReactionsFilterBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubIssueCommentReactionsFilterBuilder orderBy(final GitHubReactionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubIssueCommentReactionsFilter build() {
        return new GitHubIssueCommentReactionsFilter(content, orderBy);
    }
}
