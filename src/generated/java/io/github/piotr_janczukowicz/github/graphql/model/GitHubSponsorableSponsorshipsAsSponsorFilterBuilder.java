package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSponsorableSponsorshipsAsSponsorFilterBuilder {

    private Boolean activeOnly;
    private List<String> maintainerLogins;
    private GitHubSponsorshipOrder orderBy;

    private GitHubSponsorableSponsorshipsAsSponsorFilterBuilder() {}

    public static GitHubSponsorableSponsorshipsAsSponsorFilterBuilder builder() {
        return new GitHubSponsorableSponsorshipsAsSponsorFilterBuilder();
    }

    public static GitHubSponsorableSponsorshipsAsSponsorFilterBuilder builder(final GitHubSponsorableSponsorshipsAsSponsorFilter from) {
        return new GitHubSponsorableSponsorshipsAsSponsorFilterBuilder()
                .activeOnly(from.activeOnly())
                .maintainerLogins(from.maintainerLogins())
                .orderBy(from.orderBy());
    }

    public GitHubSponsorableSponsorshipsAsSponsorFilterBuilder activeOnly(final Boolean activeOnly) {
        this.activeOnly = activeOnly;
        return this;
    }

    public GitHubSponsorableSponsorshipsAsSponsorFilterBuilder maintainerLogins(final List<String> maintainerLogins) {
        this.maintainerLogins = maintainerLogins;
        return this;
    }

    public GitHubSponsorableSponsorshipsAsSponsorFilterBuilder orderBy(final GitHubSponsorshipOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubSponsorableSponsorshipsAsSponsorFilter build() {
        return new GitHubSponsorableSponsorshipsAsSponsorFilter(activeOnly, maintainerLogins, orderBy);
    }
}
