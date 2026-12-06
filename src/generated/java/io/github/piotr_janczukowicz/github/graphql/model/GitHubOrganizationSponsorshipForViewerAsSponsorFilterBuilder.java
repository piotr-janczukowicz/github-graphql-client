package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder {

    private Boolean activeOnly;

    private GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder() {}

    public static GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder builder() {
        return new GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder();
    }

    public static GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder builder(final GitHubOrganizationSponsorshipForViewerAsSponsorFilter from) {
        return new GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder()
                .activeOnly(from.activeOnly());
    }

    public GitHubOrganizationSponsorshipForViewerAsSponsorFilterBuilder activeOnly(final Boolean activeOnly) {
        this.activeOnly = activeOnly;
        return this;
    }

    public GitHubOrganizationSponsorshipForViewerAsSponsorFilter build() {
        return new GitHubOrganizationSponsorshipForViewerAsSponsorFilter(activeOnly);
    }
}
