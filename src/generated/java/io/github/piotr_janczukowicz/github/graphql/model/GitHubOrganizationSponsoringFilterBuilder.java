package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationSponsoringFilterBuilder {

    private GitHubSponsorOrder orderBy;

    private GitHubOrganizationSponsoringFilterBuilder() {}

    public static GitHubOrganizationSponsoringFilterBuilder builder() {
        return new GitHubOrganizationSponsoringFilterBuilder();
    }

    public static GitHubOrganizationSponsoringFilterBuilder builder(final GitHubOrganizationSponsoringFilter from) {
        return new GitHubOrganizationSponsoringFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationSponsoringFilterBuilder orderBy(final GitHubSponsorOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationSponsoringFilter build() {
        return new GitHubOrganizationSponsoringFilter(orderBy);
    }
}
