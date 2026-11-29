package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record IssueClosedByPullRequestsReferencesFilter(
        @Nullable Boolean excludeUserLinked,
        @Nullable Boolean includeClosedPrs,
        @Nullable Boolean orderByState,
        @Nullable Boolean userLinkedOnly) {}
