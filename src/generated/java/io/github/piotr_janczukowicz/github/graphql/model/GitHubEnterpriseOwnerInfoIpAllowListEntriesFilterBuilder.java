package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder {

    private GitHubIpAllowListEntryOrder orderBy;

    private GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder builder(final GitHubEnterpriseOwnerInfoIpAllowListEntriesFilter from) {
        return new GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoIpAllowListEntriesFilterBuilder orderBy(final GitHubIpAllowListEntryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoIpAllowListEntriesFilter build() {
        return new GitHubEnterpriseOwnerInfoIpAllowListEntriesFilter(orderBy);
    }
}
