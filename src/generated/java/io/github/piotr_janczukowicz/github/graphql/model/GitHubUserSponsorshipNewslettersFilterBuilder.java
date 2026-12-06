package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserSponsorshipNewslettersFilterBuilder {

    private GitHubSponsorshipNewsletterOrder orderBy;

    private GitHubUserSponsorshipNewslettersFilterBuilder() {}

    public static GitHubUserSponsorshipNewslettersFilterBuilder builder() {
        return new GitHubUserSponsorshipNewslettersFilterBuilder();
    }

    public static GitHubUserSponsorshipNewslettersFilterBuilder builder(final GitHubUserSponsorshipNewslettersFilter from) {
        return new GitHubUserSponsorshipNewslettersFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubUserSponsorshipNewslettersFilterBuilder orderBy(final GitHubSponsorshipNewsletterOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserSponsorshipNewslettersFilter build() {
        return new GitHubUserSponsorshipNewslettersFilter(orderBy);
    }
}
