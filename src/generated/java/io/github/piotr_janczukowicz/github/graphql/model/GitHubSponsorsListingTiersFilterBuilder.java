package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorsListingTiersFilterBuilder {

    private Boolean includeUnpublished;
    private GitHubSponsorsTierOrder orderBy;

    private GitHubSponsorsListingTiersFilterBuilder() {}

    public static GitHubSponsorsListingTiersFilterBuilder builder() {
        return new GitHubSponsorsListingTiersFilterBuilder();
    }

    public static GitHubSponsorsListingTiersFilterBuilder builder(final GitHubSponsorsListingTiersFilter from) {
        return new GitHubSponsorsListingTiersFilterBuilder()
                .includeUnpublished(from.includeUnpublished())
                .orderBy(from.orderBy());
    }

    public GitHubSponsorsListingTiersFilterBuilder includeUnpublished(final Boolean includeUnpublished) {
        this.includeUnpublished = includeUnpublished;
        return this;
    }

    public GitHubSponsorsListingTiersFilterBuilder orderBy(final GitHubSponsorsTierOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubSponsorsListingTiersFilter build() {
        return new GitHubSponsorsListingTiersFilter(includeUnpublished, orderBy);
    }
}
