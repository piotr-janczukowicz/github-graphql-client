package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.OffsetDateTime;
import org.jspecify.annotations.Nullable;

public record GitHubCommitHistoryFilter(
        @Nullable GitHubCommitAuthor author,
        @Nullable String path,
        @Nullable OffsetDateTime since,
        @Nullable OffsetDateTime until) {}
