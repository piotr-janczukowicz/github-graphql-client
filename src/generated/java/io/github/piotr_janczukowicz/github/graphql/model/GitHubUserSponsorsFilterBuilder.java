package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserSponsorsFilterBuilder {

    private GitHubSponsorOrder orderBy;
    private String tierId;

    private GitHubUserSponsorsFilterBuilder() {}

    public static GitHubUserSponsorsFilterBuilder builder() {
        return new GitHubUserSponsorsFilterBuilder();
    }

    public static GitHubUserSponsorsFilterBuilder builder(final GitHubUserSponsorsFilter from) {
        return new GitHubUserSponsorsFilterBuilder()
                .orderBy(from.orderBy())
                .tierId(from.tierId());
    }

    public GitHubUserSponsorsFilterBuilder orderBy(final GitHubSponsorOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserSponsorsFilterBuilder tierId(final String tierId) {
        this.tierId = tierId;
        return this;
    }

    public GitHubUserSponsorsFilter build() {
        return new GitHubUserSponsorsFilter(orderBy, tierId);
    }
}
