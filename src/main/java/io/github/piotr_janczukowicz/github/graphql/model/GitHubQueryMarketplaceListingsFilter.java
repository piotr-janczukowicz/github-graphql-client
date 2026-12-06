package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubQueryMarketplaceListingsFilter(
        @Nullable String adminId,
        @Nullable Boolean allStates,
        @Nullable String categorySlug,
        @Nullable String organizationId,
        @Nullable Boolean primaryCategoryOnly,
        @Nullable List<String> slugs,
        @Nullable Boolean useTopicAliases,
        @Nullable Boolean viewerCanAdmin,
        @Nullable Boolean withFreeTrialsOnly) {
    public GitHubQueryMarketplaceListingsFilter {
        slugs = ListUtils.copy(slugs);
    }
}
