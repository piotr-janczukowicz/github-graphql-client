package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubIssueTimelineItemsFilter(
        @Nullable List<GitHubIssueTimelineItemsItemType> itemTypes,
        @Nullable Instant since,
        @Nullable Integer skip) {
    public GitHubIssueTimelineItemsFilter {
        itemTypes = ListUtils.copy(itemTypes);
    }
}
