package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueReactionsFilterBuilder {

    private GitHubReactionContent content;
    private GitHubReactionOrder orderBy;

    private GitHubIssueReactionsFilterBuilder() {}

    public static GitHubIssueReactionsFilterBuilder builder() {
        return new GitHubIssueReactionsFilterBuilder();
    }

    public static GitHubIssueReactionsFilterBuilder builder(final GitHubIssueReactionsFilter from) {
        return new GitHubIssueReactionsFilterBuilder()
                .content(from.content())
                .orderBy(from.orderBy());
    }

    public GitHubIssueReactionsFilterBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubIssueReactionsFilterBuilder orderBy(final GitHubReactionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubIssueReactionsFilter build() {
        return new GitHubIssueReactionsFilter(content, orderBy);
    }
}
