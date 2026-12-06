package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder {

    private Boolean includePrivate;
    private GitHubSponsorshipOrder orderBy;

    private GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder() {}

    public static GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder builder() {
        return new GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder();
    }

    public static GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder builder(final GitHubSponsorsTierAdminInfoSponsorshipsFilter from) {
        return new GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder()
                .includePrivate(from.includePrivate())
                .orderBy(from.orderBy());
    }

    public GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder includePrivate(final Boolean includePrivate) {
        this.includePrivate = includePrivate;
        return this;
    }

    public GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder orderBy(final GitHubSponsorshipOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubSponsorsTierAdminInfoSponsorshipsFilter build() {
        return new GitHubSponsorsTierAdminInfoSponsorshipsFilter(includePrivate, orderBy);
    }
}
