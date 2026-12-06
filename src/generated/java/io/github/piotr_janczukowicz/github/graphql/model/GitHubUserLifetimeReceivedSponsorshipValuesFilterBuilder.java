package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder {

    private GitHubSponsorAndLifetimeValueOrder orderBy;

    private GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder() {}

    public static GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder builder() {
        return new GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder();
    }

    public static GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder builder(final GitHubUserLifetimeReceivedSponsorshipValuesFilter from) {
        return new GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubUserLifetimeReceivedSponsorshipValuesFilterBuilder orderBy(final GitHubSponsorAndLifetimeValueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserLifetimeReceivedSponsorshipValuesFilter build() {
        return new GitHubUserLifetimeReceivedSponsorshipValuesFilter(orderBy);
    }
}
