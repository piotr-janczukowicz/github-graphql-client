package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder {

    private Boolean activeOnly;

    private GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder() {}

    public static GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder builder() {
        return new GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder();
    }

    public static GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder builder(final GitHubSponsorableSponsorshipForViewerAsSponsorableFilter from) {
        return new GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder()
                .activeOnly(from.activeOnly());
    }

    public GitHubSponsorableSponsorshipForViewerAsSponsorableFilterBuilder activeOnly(final Boolean activeOnly) {
        this.activeOnly = activeOnly;
        return this;
    }

    public GitHubSponsorableSponsorshipForViewerAsSponsorableFilter build() {
        return new GitHubSponsorableSponsorshipForViewerAsSponsorableFilter(activeOnly);
    }
}
