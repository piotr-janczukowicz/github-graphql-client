package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder {

    private Boolean activeOnly;
    private Boolean includePrivate;
    private GitHubSponsorshipOrder orderBy;

    private GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder() {}

    public static GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder builder() {
        return new GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder();
    }

    public static GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder builder(final GitHubSponsorableSponsorshipsAsMaintainerFilter from) {
        return new GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder()
                .activeOnly(from.activeOnly())
                .includePrivate(from.includePrivate())
                .orderBy(from.orderBy());
    }

    public GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder activeOnly(final Boolean activeOnly) {
        this.activeOnly = activeOnly;
        return this;
    }

    public GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder includePrivate(final Boolean includePrivate) {
        this.includePrivate = includePrivate;
        return this;
    }

    public GitHubSponsorableSponsorshipsAsMaintainerFilterBuilder orderBy(final GitHubSponsorshipOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubSponsorableSponsorshipsAsMaintainerFilter build() {
        return new GitHubSponsorableSponsorshipsAsMaintainerFilter(activeOnly, includePrivate, orderBy);
    }
}
