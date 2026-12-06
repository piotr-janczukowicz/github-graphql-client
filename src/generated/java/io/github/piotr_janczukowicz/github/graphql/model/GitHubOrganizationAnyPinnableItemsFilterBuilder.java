package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationAnyPinnableItemsFilterBuilder {

    private GitHubPinnableItemType type;

    private GitHubOrganizationAnyPinnableItemsFilterBuilder() {}

    public static GitHubOrganizationAnyPinnableItemsFilterBuilder builder() {
        return new GitHubOrganizationAnyPinnableItemsFilterBuilder();
    }

    public static GitHubOrganizationAnyPinnableItemsFilterBuilder builder(final GitHubOrganizationAnyPinnableItemsFilter from) {
        return new GitHubOrganizationAnyPinnableItemsFilterBuilder()
                .type(from.type());
    }

    public GitHubOrganizationAnyPinnableItemsFilterBuilder type(final GitHubPinnableItemType type) {
        this.type = type;
        return this;
    }

    public GitHubOrganizationAnyPinnableItemsFilter build() {
        return new GitHubOrganizationAnyPinnableItemsFilter(type);
    }
}
