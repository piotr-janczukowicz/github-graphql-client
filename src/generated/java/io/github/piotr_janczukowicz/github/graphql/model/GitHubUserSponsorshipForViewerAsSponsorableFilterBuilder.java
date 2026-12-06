package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder {

    private Boolean activeOnly;

    private GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder() {}

    public static GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder builder() {
        return new GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder();
    }

    public static GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder builder(final GitHubUserSponsorshipForViewerAsSponsorableFilter from) {
        return new GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder()
                .activeOnly(from.activeOnly());
    }

    public GitHubUserSponsorshipForViewerAsSponsorableFilterBuilder activeOnly(final Boolean activeOnly) {
        this.activeOnly = activeOnly;
        return this;
    }

    public GitHubUserSponsorshipForViewerAsSponsorableFilter build() {
        return new GitHubUserSponsorshipForViewerAsSponsorableFilter(activeOnly);
    }
}
