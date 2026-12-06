package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubOrganizationPinnedItemsFilter(@Nullable List<GitHubPinnableItemType> types) {
    public GitHubOrganizationPinnedItemsFilter {
        types = ListUtils.copy(types);
    }
}
