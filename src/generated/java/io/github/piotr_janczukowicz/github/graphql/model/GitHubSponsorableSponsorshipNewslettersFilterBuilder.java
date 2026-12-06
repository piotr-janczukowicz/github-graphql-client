package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorableSponsorshipNewslettersFilterBuilder {

    private GitHubSponsorshipNewsletterOrder orderBy;

    private GitHubSponsorableSponsorshipNewslettersFilterBuilder() {}

    public static GitHubSponsorableSponsorshipNewslettersFilterBuilder builder() {
        return new GitHubSponsorableSponsorshipNewslettersFilterBuilder();
    }

    public static GitHubSponsorableSponsorshipNewslettersFilterBuilder builder(final GitHubSponsorableSponsorshipNewslettersFilter from) {
        return new GitHubSponsorableSponsorshipNewslettersFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubSponsorableSponsorshipNewslettersFilterBuilder orderBy(final GitHubSponsorshipNewsletterOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubSponsorableSponsorshipNewslettersFilter build() {
        return new GitHubSponsorableSponsorshipNewslettersFilter(orderBy);
    }
}
