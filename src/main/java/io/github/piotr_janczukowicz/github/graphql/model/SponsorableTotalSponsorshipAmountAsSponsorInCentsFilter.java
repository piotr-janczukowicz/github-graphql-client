package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record SponsorableTotalSponsorshipAmountAsSponsorInCentsFilter(
        @Nullable Instant since,
        @Nullable List<String> sponsorableLogins,
        @Nullable Instant until) {
    public SponsorableTotalSponsorshipAmountAsSponsorInCentsFilter {
        sponsorableLogins = ListUtils.copy(sponsorableLogins);
    }
}
