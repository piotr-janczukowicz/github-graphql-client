package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReactableReactionsFilterBuilder {

    private GitHubReactionContent content;
    private GitHubReactionOrder orderBy;

    private GitHubReactableReactionsFilterBuilder() {}

    public static GitHubReactableReactionsFilterBuilder builder() {
        return new GitHubReactableReactionsFilterBuilder();
    }

    public static GitHubReactableReactionsFilterBuilder builder(final GitHubReactableReactionsFilter from) {
        return new GitHubReactableReactionsFilterBuilder()
                .content(from.content())
                .orderBy(from.orderBy());
    }

    public GitHubReactableReactionsFilterBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubReactableReactionsFilterBuilder orderBy(final GitHubReactionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubReactableReactionsFilter build() {
        return new GitHubReactableReactionsFilter(content, orderBy);
    }
}
