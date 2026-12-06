package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubUserSponsorsActivitiesFilterBuilder {

    private List<GitHubSponsorsActivityAction> actions;
    private Boolean includeAsSponsor;
    private Boolean includePrivate;
    private GitHubSponsorsActivityOrder orderBy;
    private GitHubSponsorsActivityPeriod period;
    private Instant since;
    private Instant until;

    private GitHubUserSponsorsActivitiesFilterBuilder() {}

    public static GitHubUserSponsorsActivitiesFilterBuilder builder() {
        return new GitHubUserSponsorsActivitiesFilterBuilder();
    }

    public static GitHubUserSponsorsActivitiesFilterBuilder builder(final GitHubUserSponsorsActivitiesFilter from) {
        return new GitHubUserSponsorsActivitiesFilterBuilder()
                .actions(from.actions())
                .includeAsSponsor(from.includeAsSponsor())
                .includePrivate(from.includePrivate())
                .orderBy(from.orderBy())
                .period(from.period())
                .since(from.since())
                .until(from.until());
    }

    public GitHubUserSponsorsActivitiesFilterBuilder actions(final List<GitHubSponsorsActivityAction> actions) {
        this.actions = actions;
        return this;
    }

    public GitHubUserSponsorsActivitiesFilterBuilder includeAsSponsor(final Boolean includeAsSponsor) {
        this.includeAsSponsor = includeAsSponsor;
        return this;
    }

    public GitHubUserSponsorsActivitiesFilterBuilder includePrivate(final Boolean includePrivate) {
        this.includePrivate = includePrivate;
        return this;
    }

    public GitHubUserSponsorsActivitiesFilterBuilder orderBy(final GitHubSponsorsActivityOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserSponsorsActivitiesFilterBuilder period(final GitHubSponsorsActivityPeriod period) {
        this.period = period;
        return this;
    }

    public GitHubUserSponsorsActivitiesFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubUserSponsorsActivitiesFilterBuilder until(final Instant until) {
        this.until = until;
        return this;
    }

    public GitHubUserSponsorsActivitiesFilter build() {
        return new GitHubUserSponsorsActivitiesFilter(actions, includeAsSponsor, includePrivate, orderBy, period, since, until);
    }
}
