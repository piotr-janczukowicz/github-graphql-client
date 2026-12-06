package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserPinnableItemsFilterBuilder {

    private List<GitHubPinnableItemType> types;

    private GitHubUserPinnableItemsFilterBuilder() {}

    public static GitHubUserPinnableItemsFilterBuilder builder() {
        return new GitHubUserPinnableItemsFilterBuilder();
    }

    public static GitHubUserPinnableItemsFilterBuilder builder(final GitHubUserPinnableItemsFilter from) {
        return new GitHubUserPinnableItemsFilterBuilder()
                .types(from.types());
    }

    public GitHubUserPinnableItemsFilterBuilder types(final List<GitHubPinnableItemType> types) {
        this.types = types;
        return this;
    }

    public GitHubUserPinnableItemsFilter build() {
        return new GitHubUserPinnableItemsFilter(types);
    }
}
