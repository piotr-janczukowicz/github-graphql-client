package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder {

    private Boolean activeOnly;

    private GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder() {}

    public static GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder builder() {
        return new GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder();
    }

    public static GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder builder(final GitHubOrganizationSponsorshipForViewerAsSponsorableFilter from) {
        return new GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder()
                .activeOnly(from.activeOnly());
    }

    public GitHubOrganizationSponsorshipForViewerAsSponsorableFilterBuilder activeOnly(final Boolean activeOnly) {
        this.activeOnly = activeOnly;
        return this;
    }

    public GitHubOrganizationSponsorshipForViewerAsSponsorableFilter build() {
        return new GitHubOrganizationSponsorshipForViewerAsSponsorableFilter(activeOnly);
    }
}
