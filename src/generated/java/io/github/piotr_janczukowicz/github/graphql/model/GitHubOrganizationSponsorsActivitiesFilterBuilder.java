package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubOrganizationSponsorsActivitiesFilterBuilder {

    private List<GitHubSponsorsActivityAction> actions;
    private Boolean includeAsSponsor;
    private Boolean includePrivate;
    private GitHubSponsorsActivityOrder orderBy;
    private GitHubSponsorsActivityPeriod period;
    private Instant since;
    private Instant until;

    private GitHubOrganizationSponsorsActivitiesFilterBuilder() {}

    public static GitHubOrganizationSponsorsActivitiesFilterBuilder builder() {
        return new GitHubOrganizationSponsorsActivitiesFilterBuilder();
    }

    public static GitHubOrganizationSponsorsActivitiesFilterBuilder builder(final GitHubOrganizationSponsorsActivitiesFilter from) {
        return new GitHubOrganizationSponsorsActivitiesFilterBuilder()
                .actions(from.actions())
                .includeAsSponsor(from.includeAsSponsor())
                .includePrivate(from.includePrivate())
                .orderBy(from.orderBy())
                .period(from.period())
                .since(from.since())
                .until(from.until());
    }

    public GitHubOrganizationSponsorsActivitiesFilterBuilder actions(final List<GitHubSponsorsActivityAction> actions) {
        this.actions = actions;
        return this;
    }

    public GitHubOrganizationSponsorsActivitiesFilterBuilder includeAsSponsor(final Boolean includeAsSponsor) {
        this.includeAsSponsor = includeAsSponsor;
        return this;
    }

    public GitHubOrganizationSponsorsActivitiesFilterBuilder includePrivate(final Boolean includePrivate) {
        this.includePrivate = includePrivate;
        return this;
    }

    public GitHubOrganizationSponsorsActivitiesFilterBuilder orderBy(final GitHubSponsorsActivityOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationSponsorsActivitiesFilterBuilder period(final GitHubSponsorsActivityPeriod period) {
        this.period = period;
        return this;
    }

    public GitHubOrganizationSponsorsActivitiesFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubOrganizationSponsorsActivitiesFilterBuilder until(final Instant until) {
        this.until = until;
        return this;
    }

    public GitHubOrganizationSponsorsActivitiesFilter build() {
        return new GitHubOrganizationSponsorsActivitiesFilter(actions, includeAsSponsor, includePrivate, orderBy, period, since, until);
    }
}
