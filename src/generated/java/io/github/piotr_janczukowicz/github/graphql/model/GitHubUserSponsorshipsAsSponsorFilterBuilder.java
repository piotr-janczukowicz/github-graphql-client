package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserSponsorshipsAsSponsorFilterBuilder {

    private Boolean activeOnly;
    private List<String> maintainerLogins;
    private GitHubSponsorshipOrder orderBy;

    private GitHubUserSponsorshipsAsSponsorFilterBuilder() {}

    public static GitHubUserSponsorshipsAsSponsorFilterBuilder builder() {
        return new GitHubUserSponsorshipsAsSponsorFilterBuilder();
    }

    public static GitHubUserSponsorshipsAsSponsorFilterBuilder builder(final GitHubUserSponsorshipsAsSponsorFilter from) {
        return new GitHubUserSponsorshipsAsSponsorFilterBuilder()
                .activeOnly(from.activeOnly())
                .maintainerLogins(from.maintainerLogins())
                .orderBy(from.orderBy());
    }

    public GitHubUserSponsorshipsAsSponsorFilterBuilder activeOnly(final Boolean activeOnly) {
        this.activeOnly = activeOnly;
        return this;
    }

    public GitHubUserSponsorshipsAsSponsorFilterBuilder maintainerLogins(final List<String> maintainerLogins) {
        this.maintainerLogins = maintainerLogins;
        return this;
    }

    public GitHubUserSponsorshipsAsSponsorFilterBuilder orderBy(final GitHubSponsorshipOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserSponsorshipsAsSponsorFilter build() {
        return new GitHubUserSponsorshipsAsSponsorFilter(activeOnly, maintainerLogins, orderBy);
    }
}
