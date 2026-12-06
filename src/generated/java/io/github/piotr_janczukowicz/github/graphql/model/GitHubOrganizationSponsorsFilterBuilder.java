package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationSponsorsFilterBuilder {

    private GitHubSponsorOrder orderBy;
    private String tierId;

    private GitHubOrganizationSponsorsFilterBuilder() {}

    public static GitHubOrganizationSponsorsFilterBuilder builder() {
        return new GitHubOrganizationSponsorsFilterBuilder();
    }

    public static GitHubOrganizationSponsorsFilterBuilder builder(final GitHubOrganizationSponsorsFilter from) {
        return new GitHubOrganizationSponsorsFilterBuilder()
                .orderBy(from.orderBy())
                .tierId(from.tierId());
    }

    public GitHubOrganizationSponsorsFilterBuilder orderBy(final GitHubSponsorOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationSponsorsFilterBuilder tierId(final String tierId) {
        this.tierId = tierId;
        return this;
    }

    public GitHubOrganizationSponsorsFilter build() {
        return new GitHubOrganizationSponsorsFilter(orderBy, tierId);
    }
}
