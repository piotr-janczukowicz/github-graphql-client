package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserAnyPinnableItemsFilterBuilder {

    private GitHubPinnableItemType type;

    private GitHubUserAnyPinnableItemsFilterBuilder() {}

    public static GitHubUserAnyPinnableItemsFilterBuilder builder() {
        return new GitHubUserAnyPinnableItemsFilterBuilder();
    }

    public static GitHubUserAnyPinnableItemsFilterBuilder builder(final GitHubUserAnyPinnableItemsFilter from) {
        return new GitHubUserAnyPinnableItemsFilterBuilder()
                .type(from.type());
    }

    public GitHubUserAnyPinnableItemsFilterBuilder type(final GitHubPinnableItemType type) {
        this.type = type;
        return this;
    }

    public GitHubUserAnyPinnableItemsFilter build() {
        return new GitHubUserAnyPinnableItemsFilter(type);
    }
}
