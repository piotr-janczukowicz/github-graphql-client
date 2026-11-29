package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.OffsetDateTime;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CommitHistoryFilter(
        @Nullable CommitAuthor author,
        @Nullable String path,
        @Nullable OffsetDateTime since,
        @Nullable OffsetDateTime until) {}
