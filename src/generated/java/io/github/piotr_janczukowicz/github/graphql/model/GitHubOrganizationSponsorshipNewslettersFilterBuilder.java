package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationSponsorshipNewslettersFilterBuilder {

    private GitHubSponsorshipNewsletterOrder orderBy;

    private GitHubOrganizationSponsorshipNewslettersFilterBuilder() {}

    public static GitHubOrganizationSponsorshipNewslettersFilterBuilder builder() {
        return new GitHubOrganizationSponsorshipNewslettersFilterBuilder();
    }

    public static GitHubOrganizationSponsorshipNewslettersFilterBuilder builder(final GitHubOrganizationSponsorshipNewslettersFilter from) {
        return new GitHubOrganizationSponsorshipNewslettersFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationSponsorshipNewslettersFilterBuilder orderBy(final GitHubSponsorshipNewsletterOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationSponsorshipNewslettersFilter build() {
        return new GitHubOrganizationSponsorshipNewslettersFilter(orderBy);
    }
}
