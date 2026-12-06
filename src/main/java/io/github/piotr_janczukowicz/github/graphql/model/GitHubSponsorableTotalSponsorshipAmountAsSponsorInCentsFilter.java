package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilter(
        @Nullable Instant since,
        @Nullable List<String> sponsorableLogins,
        @Nullable Instant until) {
    public GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilter {
        sponsorableLogins = ListUtils.copy(sponsorableLogins);
    }
}
