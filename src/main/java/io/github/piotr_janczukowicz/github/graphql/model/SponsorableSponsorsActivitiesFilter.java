package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record SponsorableSponsorsActivitiesFilter(
        @Nullable List<SponsorsActivityAction> actions,
        @Nullable Boolean includeAsSponsor,
        @Nullable Boolean includePrivate,
        @Nullable SponsorsActivityOrder orderBy,
        @Nullable SponsorsActivityPeriod period,
        @Nullable Instant since,
        @Nullable Instant until) {
    public SponsorableSponsorsActivitiesFilter {
        actions = ListUtils.copy(actions);
    }
}
