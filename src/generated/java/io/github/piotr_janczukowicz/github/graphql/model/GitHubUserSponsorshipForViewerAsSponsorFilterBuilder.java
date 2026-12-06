package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserSponsorshipForViewerAsSponsorFilterBuilder {

    private Boolean activeOnly;

    private GitHubUserSponsorshipForViewerAsSponsorFilterBuilder() {}

    public static GitHubUserSponsorshipForViewerAsSponsorFilterBuilder builder() {
        return new GitHubUserSponsorshipForViewerAsSponsorFilterBuilder();
    }

    public static GitHubUserSponsorshipForViewerAsSponsorFilterBuilder builder(final GitHubUserSponsorshipForViewerAsSponsorFilter from) {
        return new GitHubUserSponsorshipForViewerAsSponsorFilterBuilder()
                .activeOnly(from.activeOnly());
    }

    public GitHubUserSponsorshipForViewerAsSponsorFilterBuilder activeOnly(final Boolean activeOnly) {
        this.activeOnly = activeOnly;
        return this;
    }

    public GitHubUserSponsorshipForViewerAsSponsorFilter build() {
        return new GitHubUserSponsorshipForViewerAsSponsorFilter(activeOnly);
    }
}
