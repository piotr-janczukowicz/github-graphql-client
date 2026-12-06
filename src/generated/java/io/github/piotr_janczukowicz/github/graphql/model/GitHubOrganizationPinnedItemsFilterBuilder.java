package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationPinnedItemsFilterBuilder {

    private List<GitHubPinnableItemType> types;

    private GitHubOrganizationPinnedItemsFilterBuilder() {}

    public static GitHubOrganizationPinnedItemsFilterBuilder builder() {
        return new GitHubOrganizationPinnedItemsFilterBuilder();
    }

    public static GitHubOrganizationPinnedItemsFilterBuilder builder(final GitHubOrganizationPinnedItemsFilter from) {
        return new GitHubOrganizationPinnedItemsFilterBuilder()
                .types(from.types());
    }

    public GitHubOrganizationPinnedItemsFilterBuilder types(final List<GitHubPinnableItemType> types) {
        this.types = types;
        return this;
    }

    public GitHubOrganizationPinnedItemsFilter build() {
        return new GitHubOrganizationPinnedItemsFilter(types);
    }
}
