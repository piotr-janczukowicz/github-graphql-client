package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubSponsorableSponsorsActivitiesFilter(
        @Nullable List<GitHubSponsorsActivityAction> actions,
        @Nullable Boolean includeAsSponsor,
        @Nullable Boolean includePrivate,
        @Nullable GitHubSponsorsActivityOrder orderBy,
        @Nullable GitHubSponsorsActivityPeriod period,
        @Nullable Instant since,
        @Nullable Instant until) {
    public GitHubSponsorableSponsorsActivitiesFilter {
        actions = ListUtils.copy(actions);
    }
}
