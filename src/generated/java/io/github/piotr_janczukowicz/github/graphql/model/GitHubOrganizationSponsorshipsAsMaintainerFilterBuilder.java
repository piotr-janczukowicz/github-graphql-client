package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder {

    private Boolean activeOnly;
    private Boolean includePrivate;
    private GitHubSponsorshipOrder orderBy;

    private GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder() {}

    public static GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder builder() {
        return new GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder();
    }

    public static GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder builder(final GitHubOrganizationSponsorshipsAsMaintainerFilter from) {
        return new GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder()
                .activeOnly(from.activeOnly())
                .includePrivate(from.includePrivate())
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder activeOnly(final Boolean activeOnly) {
        this.activeOnly = activeOnly;
        return this;
    }

    public GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder includePrivate(final Boolean includePrivate) {
        this.includePrivate = includePrivate;
        return this;
    }

    public GitHubOrganizationSponsorshipsAsMaintainerFilterBuilder orderBy(final GitHubSponsorshipOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationSponsorshipsAsMaintainerFilter build() {
        return new GitHubOrganizationSponsorshipsAsMaintainerFilter(activeOnly, includePrivate, orderBy);
    }
}
