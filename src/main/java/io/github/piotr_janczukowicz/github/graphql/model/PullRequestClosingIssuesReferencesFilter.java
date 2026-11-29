package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record PullRequestClosingIssuesReferencesFilter(
        @Nullable Boolean excludeUserLinked,
        @Nullable IssueOrder orderBy,
        @Nullable Boolean userLinkedOnly) {}
