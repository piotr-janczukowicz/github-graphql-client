package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationSponsorshipsAsSponsorFilterBuilder {

    private Boolean activeOnly;
    private List<String> maintainerLogins;
    private GitHubSponsorshipOrder orderBy;

    private GitHubOrganizationSponsorshipsAsSponsorFilterBuilder() {}

    public static GitHubOrganizationSponsorshipsAsSponsorFilterBuilder builder() {
        return new GitHubOrganizationSponsorshipsAsSponsorFilterBuilder();
    }

    public static GitHubOrganizationSponsorshipsAsSponsorFilterBuilder builder(final GitHubOrganizationSponsorshipsAsSponsorFilter from) {
        return new GitHubOrganizationSponsorshipsAsSponsorFilterBuilder()
                .activeOnly(from.activeOnly())
                .maintainerLogins(from.maintainerLogins())
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationSponsorshipsAsSponsorFilterBuilder activeOnly(final Boolean activeOnly) {
        this.activeOnly = activeOnly;
        return this;
    }

    public GitHubOrganizationSponsorshipsAsSponsorFilterBuilder maintainerLogins(final List<String> maintainerLogins) {
        this.maintainerLogins = maintainerLogins;
        return this;
    }

    public GitHubOrganizationSponsorshipsAsSponsorFilterBuilder orderBy(final GitHubSponsorshipOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationSponsorshipsAsSponsorFilter build() {
        return new GitHubOrganizationSponsorshipsAsSponsorFilter(activeOnly, maintainerLogins, orderBy);
    }
}
