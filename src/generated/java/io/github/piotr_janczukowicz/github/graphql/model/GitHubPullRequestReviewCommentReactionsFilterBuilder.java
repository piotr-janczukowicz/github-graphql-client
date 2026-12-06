package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewCommentReactionsFilterBuilder {

    private GitHubReactionContent content;
    private GitHubReactionOrder orderBy;

    private GitHubPullRequestReviewCommentReactionsFilterBuilder() {}

    public static GitHubPullRequestReviewCommentReactionsFilterBuilder builder() {
        return new GitHubPullRequestReviewCommentReactionsFilterBuilder();
    }

    public static GitHubPullRequestReviewCommentReactionsFilterBuilder builder(final GitHubPullRequestReviewCommentReactionsFilter from) {
        return new GitHubPullRequestReviewCommentReactionsFilterBuilder()
                .content(from.content())
                .orderBy(from.orderBy());
    }

    public GitHubPullRequestReviewCommentReactionsFilterBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubPullRequestReviewCommentReactionsFilterBuilder orderBy(final GitHubReactionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubPullRequestReviewCommentReactionsFilter build() {
        return new GitHubPullRequestReviewCommentReactionsFilter(content, orderBy);
    }
}
