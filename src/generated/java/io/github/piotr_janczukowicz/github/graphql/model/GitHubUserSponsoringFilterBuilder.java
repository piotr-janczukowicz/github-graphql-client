package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserSponsoringFilterBuilder {

    private GitHubSponsorOrder orderBy;

    private GitHubUserSponsoringFilterBuilder() {}

    public static GitHubUserSponsoringFilterBuilder builder() {
        return new GitHubUserSponsoringFilterBuilder();
    }

    public static GitHubUserSponsoringFilterBuilder builder(final GitHubUserSponsoringFilter from) {
        return new GitHubUserSponsoringFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubUserSponsoringFilterBuilder orderBy(final GitHubSponsorOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserSponsoringFilter build() {
        return new GitHubUserSponsoringFilter(orderBy);
    }
}
