package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder {

    private GitHubSponsorAndLifetimeValueOrder orderBy;

    private GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder() {}

    public static GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder builder() {
        return new GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder();
    }

    public static GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder builder(final GitHubOrganizationLifetimeReceivedSponsorshipValuesFilter from) {
        return new GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationLifetimeReceivedSponsorshipValuesFilterBuilder orderBy(final GitHubSponsorAndLifetimeValueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationLifetimeReceivedSponsorshipValuesFilter build() {
        return new GitHubOrganizationLifetimeReceivedSponsorshipValuesFilter(orderBy);
    }
}
