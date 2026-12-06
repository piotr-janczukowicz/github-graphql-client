package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAppIpAllowListEntriesFilterBuilder {

    private GitHubIpAllowListEntryOrder orderBy;

    private GitHubAppIpAllowListEntriesFilterBuilder() {}

    public static GitHubAppIpAllowListEntriesFilterBuilder builder() {
        return new GitHubAppIpAllowListEntriesFilterBuilder();
    }

    public static GitHubAppIpAllowListEntriesFilterBuilder builder(final GitHubAppIpAllowListEntriesFilter from) {
        return new GitHubAppIpAllowListEntriesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubAppIpAllowListEntriesFilterBuilder orderBy(final GitHubIpAllowListEntryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubAppIpAllowListEntriesFilter build() {
        return new GitHubAppIpAllowListEntriesFilter(orderBy);
    }
}
