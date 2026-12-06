package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationPinnableItemsFilterBuilder {

    private List<GitHubPinnableItemType> types;

    private GitHubOrganizationPinnableItemsFilterBuilder() {}

    public static GitHubOrganizationPinnableItemsFilterBuilder builder() {
        return new GitHubOrganizationPinnableItemsFilterBuilder();
    }

    public static GitHubOrganizationPinnableItemsFilterBuilder builder(final GitHubOrganizationPinnableItemsFilter from) {
        return new GitHubOrganizationPinnableItemsFilterBuilder()
                .types(from.types());
    }

    public GitHubOrganizationPinnableItemsFilterBuilder types(final List<GitHubPinnableItemType> types) {
        this.types = types;
        return this;
    }

    public GitHubOrganizationPinnableItemsFilter build() {
        return new GitHubOrganizationPinnableItemsFilter(types);
    }
}
