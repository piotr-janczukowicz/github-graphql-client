package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorableSponsoringFilterBuilder {

    private GitHubSponsorOrder orderBy;

    private GitHubSponsorableSponsoringFilterBuilder() {}

    public static GitHubSponsorableSponsoringFilterBuilder builder() {
        return new GitHubSponsorableSponsoringFilterBuilder();
    }

    public static GitHubSponsorableSponsoringFilterBuilder builder(final GitHubSponsorableSponsoringFilter from) {
        return new GitHubSponsorableSponsoringFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubSponsorableSponsoringFilterBuilder orderBy(final GitHubSponsorOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubSponsorableSponsoringFilter build() {
        return new GitHubSponsorableSponsoringFilter(orderBy);
    }
}
