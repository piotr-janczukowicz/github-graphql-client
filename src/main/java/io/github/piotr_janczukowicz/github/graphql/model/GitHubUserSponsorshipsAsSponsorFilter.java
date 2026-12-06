package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubUserSponsorshipsAsSponsorFilter(
        @Nullable Boolean activeOnly,
        @Nullable List<String> maintainerLogins,
        @Nullable GitHubSponsorshipOrder orderBy) {
    public GitHubUserSponsorshipsAsSponsorFilter {
        maintainerLogins = ListUtils.copy(maintainerLogins);
    }
}
