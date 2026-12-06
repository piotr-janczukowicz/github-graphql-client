package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReleaseReactionsFilterBuilder {

    private GitHubReactionContent content;
    private GitHubReactionOrder orderBy;

    private GitHubReleaseReactionsFilterBuilder() {}

    public static GitHubReleaseReactionsFilterBuilder builder() {
        return new GitHubReleaseReactionsFilterBuilder();
    }

    public static GitHubReleaseReactionsFilterBuilder builder(final GitHubReleaseReactionsFilter from) {
        return new GitHubReleaseReactionsFilterBuilder()
                .content(from.content())
                .orderBy(from.orderBy());
    }

    public GitHubReleaseReactionsFilterBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubReleaseReactionsFilterBuilder orderBy(final GitHubReactionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubReleaseReactionsFilter build() {
        return new GitHubReleaseReactionsFilter(content, orderBy);
    }
}
