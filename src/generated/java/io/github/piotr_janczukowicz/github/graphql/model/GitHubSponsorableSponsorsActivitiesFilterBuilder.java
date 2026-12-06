package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubSponsorableSponsorsActivitiesFilterBuilder {

    private List<GitHubSponsorsActivityAction> actions;
    private Boolean includeAsSponsor;
    private Boolean includePrivate;
    private GitHubSponsorsActivityOrder orderBy;
    private GitHubSponsorsActivityPeriod period;
    private Instant since;
    private Instant until;

    private GitHubSponsorableSponsorsActivitiesFilterBuilder() {}

    public static GitHubSponsorableSponsorsActivitiesFilterBuilder builder() {
        return new GitHubSponsorableSponsorsActivitiesFilterBuilder();
    }

    public static GitHubSponsorableSponsorsActivitiesFilterBuilder builder(final GitHubSponsorableSponsorsActivitiesFilter from) {
        return new GitHubSponsorableSponsorsActivitiesFilterBuilder()
                .actions(from.actions())
                .includeAsSponsor(from.includeAsSponsor())
                .includePrivate(from.includePrivate())
                .orderBy(from.orderBy())
                .period(from.period())
                .since(from.since())
                .until(from.until());
    }

    public GitHubSponsorableSponsorsActivitiesFilterBuilder actions(final List<GitHubSponsorsActivityAction> actions) {
        this.actions = actions;
        return this;
    }

    public GitHubSponsorableSponsorsActivitiesFilterBuilder includeAsSponsor(final Boolean includeAsSponsor) {
        this.includeAsSponsor = includeAsSponsor;
        return this;
    }

    public GitHubSponsorableSponsorsActivitiesFilterBuilder includePrivate(final Boolean includePrivate) {
        this.includePrivate = includePrivate;
        return this;
    }

    public GitHubSponsorableSponsorsActivitiesFilterBuilder orderBy(final GitHubSponsorsActivityOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubSponsorableSponsorsActivitiesFilterBuilder period(final GitHubSponsorsActivityPeriod period) {
        this.period = period;
        return this;
    }

    public GitHubSponsorableSponsorsActivitiesFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubSponsorableSponsorsActivitiesFilterBuilder until(final Instant until) {
        this.until = until;
        return this;
    }

    public GitHubSponsorableSponsorsActivitiesFilter build() {
        return new GitHubSponsorableSponsorsActivitiesFilter(actions, includeAsSponsor, includePrivate, orderBy, period, since, until);
    }
}
