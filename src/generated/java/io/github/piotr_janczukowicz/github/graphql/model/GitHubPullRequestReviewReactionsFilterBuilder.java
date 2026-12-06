package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReviewReactionsFilterBuilder {

    private GitHubReactionContent content;
    private GitHubReactionOrder orderBy;

    private GitHubPullRequestReviewReactionsFilterBuilder() {}

    public static GitHubPullRequestReviewReactionsFilterBuilder builder() {
        return new GitHubPullRequestReviewReactionsFilterBuilder();
    }

    public static GitHubPullRequestReviewReactionsFilterBuilder builder(final GitHubPullRequestReviewReactionsFilter from) {
        return new GitHubPullRequestReviewReactionsFilterBuilder()
                .content(from.content())
                .orderBy(from.orderBy());
    }

    public GitHubPullRequestReviewReactionsFilterBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubPullRequestReviewReactionsFilterBuilder orderBy(final GitHubReactionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubPullRequestReviewReactionsFilter build() {
        return new GitHubPullRequestReviewReactionsFilter(content, orderBy);
    }
}
