package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserPinnedItemsFilterBuilder {

    private List<GitHubPinnableItemType> types;

    private GitHubUserPinnedItemsFilterBuilder() {}

    public static GitHubUserPinnedItemsFilterBuilder builder() {
        return new GitHubUserPinnedItemsFilterBuilder();
    }

    public static GitHubUserPinnedItemsFilterBuilder builder(final GitHubUserPinnedItemsFilter from) {
        return new GitHubUserPinnedItemsFilterBuilder()
                .types(from.types());
    }

    public GitHubUserPinnedItemsFilterBuilder types(final List<GitHubPinnableItemType> types) {
        this.types = types;
        return this;
    }

    public GitHubUserPinnedItemsFilter build() {
        return new GitHubUserPinnedItemsFilter(types);
    }
}
