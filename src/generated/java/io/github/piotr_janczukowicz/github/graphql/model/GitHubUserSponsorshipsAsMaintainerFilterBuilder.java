package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserSponsorshipsAsMaintainerFilterBuilder {

    private Boolean activeOnly;
    private Boolean includePrivate;
    private GitHubSponsorshipOrder orderBy;

    private GitHubUserSponsorshipsAsMaintainerFilterBuilder() {}

    public static GitHubUserSponsorshipsAsMaintainerFilterBuilder builder() {
        return new GitHubUserSponsorshipsAsMaintainerFilterBuilder();
    }

    public static GitHubUserSponsorshipsAsMaintainerFilterBuilder builder(final GitHubUserSponsorshipsAsMaintainerFilter from) {
        return new GitHubUserSponsorshipsAsMaintainerFilterBuilder()
                .activeOnly(from.activeOnly())
                .includePrivate(from.includePrivate())
                .orderBy(from.orderBy());
    }

    public GitHubUserSponsorshipsAsMaintainerFilterBuilder activeOnly(final Boolean activeOnly) {
        this.activeOnly = activeOnly;
        return this;
    }

    public GitHubUserSponsorshipsAsMaintainerFilterBuilder includePrivate(final Boolean includePrivate) {
        this.includePrivate = includePrivate;
        return this;
    }

    public GitHubUserSponsorshipsAsMaintainerFilterBuilder orderBy(final GitHubSponsorshipOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserSponsorshipsAsMaintainerFilter build() {
        return new GitHubUserSponsorshipsAsMaintainerFilter(activeOnly, includePrivate, orderBy);
    }
}
