package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestReactionsFilterBuilder {

    private GitHubReactionContent content;
    private GitHubReactionOrder orderBy;

    private GitHubPullRequestReactionsFilterBuilder() {}

    public static GitHubPullRequestReactionsFilterBuilder builder() {
        return new GitHubPullRequestReactionsFilterBuilder();
    }

    public static GitHubPullRequestReactionsFilterBuilder builder(final GitHubPullRequestReactionsFilter from) {
        return new GitHubPullRequestReactionsFilterBuilder()
                .content(from.content())
                .orderBy(from.orderBy());
    }

    public GitHubPullRequestReactionsFilterBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubPullRequestReactionsFilterBuilder orderBy(final GitHubReactionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubPullRequestReactionsFilter build() {
        return new GitHubPullRequestReactionsFilter(content, orderBy);
    }
}
