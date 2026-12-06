package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder {

    private Boolean activeOnly;

    private GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder() {}

    public static GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder builder() {
        return new GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder();
    }

    public static GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder builder(final GitHubSponsorableSponsorshipForViewerAsSponsorFilter from) {
        return new GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder()
                .activeOnly(from.activeOnly());
    }

    public GitHubSponsorableSponsorshipForViewerAsSponsorFilterBuilder activeOnly(final Boolean activeOnly) {
        this.activeOnly = activeOnly;
        return this;
    }

    public GitHubSponsorableSponsorshipForViewerAsSponsorFilter build() {
        return new GitHubSponsorableSponsorshipForViewerAsSponsorFilter(activeOnly);
    }
}
