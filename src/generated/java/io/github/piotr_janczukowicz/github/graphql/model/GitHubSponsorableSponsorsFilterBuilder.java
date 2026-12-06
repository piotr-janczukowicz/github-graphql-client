package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorableSponsorsFilterBuilder {

    private GitHubSponsorOrder orderBy;
    private String tierId;

    private GitHubSponsorableSponsorsFilterBuilder() {}

    public static GitHubSponsorableSponsorsFilterBuilder builder() {
        return new GitHubSponsorableSponsorsFilterBuilder();
    }

    public static GitHubSponsorableSponsorsFilterBuilder builder(final GitHubSponsorableSponsorsFilter from) {
        return new GitHubSponsorableSponsorsFilterBuilder()
                .orderBy(from.orderBy())
                .tierId(from.tierId());
    }

    public GitHubSponsorableSponsorsFilterBuilder orderBy(final GitHubSponsorOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubSponsorableSponsorsFilterBuilder tierId(final String tierId) {
        this.tierId = tierId;
        return this;
    }

    public GitHubSponsorableSponsorsFilter build() {
        return new GitHubSponsorableSponsorsFilter(orderBy, tierId);
    }
}
