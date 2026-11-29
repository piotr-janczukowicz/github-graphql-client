package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record IssueTimelineItemsFilter(
        @Nullable List<IssueTimelineItemsItemType> itemTypes,
        @Nullable Instant since,
        @Nullable Integer skip) {
    public IssueTimelineItemsFilter {
        itemTypes = ListUtils.copy(itemTypes);
    }
}
