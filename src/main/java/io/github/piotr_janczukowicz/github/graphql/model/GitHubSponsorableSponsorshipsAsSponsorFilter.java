package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubSponsorableSponsorshipsAsSponsorFilter(
        @Nullable Boolean activeOnly,
        @Nullable List<String> maintainerLogins,
        @Nullable GitHubSponsorshipOrder orderBy) {
    public GitHubSponsorableSponsorshipsAsSponsorFilter {
        maintainerLogins = ListUtils.copy(maintainerLogins);
    }
}
