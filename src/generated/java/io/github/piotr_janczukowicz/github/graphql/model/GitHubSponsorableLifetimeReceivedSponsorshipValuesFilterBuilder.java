package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder {

    private GitHubSponsorAndLifetimeValueOrder orderBy;

    private GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder() {}

    public static GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder builder() {
        return new GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder();
    }

    public static GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder builder(final GitHubSponsorableLifetimeReceivedSponsorshipValuesFilter from) {
        return new GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubSponsorableLifetimeReceivedSponsorshipValuesFilterBuilder orderBy(final GitHubSponsorAndLifetimeValueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubSponsorableLifetimeReceivedSponsorshipValuesFilter build() {
        return new GitHubSponsorableLifetimeReceivedSponsorshipValuesFilter(orderBy);
    }
}
