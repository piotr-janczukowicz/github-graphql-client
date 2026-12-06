package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationIpAllowListEntriesFilterBuilder {

    private GitHubIpAllowListEntryOrder orderBy;

    private GitHubOrganizationIpAllowListEntriesFilterBuilder() {}

    public static GitHubOrganizationIpAllowListEntriesFilterBuilder builder() {
        return new GitHubOrganizationIpAllowListEntriesFilterBuilder();
    }

    public static GitHubOrganizationIpAllowListEntriesFilterBuilder builder(final GitHubOrganizationIpAllowListEntriesFilter from) {
        return new GitHubOrganizationIpAllowListEntriesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationIpAllowListEntriesFilterBuilder orderBy(final GitHubIpAllowListEntryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationIpAllowListEntriesFilter build() {
        return new GitHubOrganizationIpAllowListEntriesFilter(orderBy);
    }
}
