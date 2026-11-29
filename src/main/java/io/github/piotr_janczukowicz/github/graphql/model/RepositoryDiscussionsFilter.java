package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RepositoryDiscussionsFilter(
        @Nullable Boolean answered,
        @Nullable String categoryId,
        @Nullable DiscussionOrder orderBy,
        @Nullable List<DiscussionState> states) {
    public RepositoryDiscussionsFilter {
        states = ListUtils.copy(states);
    }
}
