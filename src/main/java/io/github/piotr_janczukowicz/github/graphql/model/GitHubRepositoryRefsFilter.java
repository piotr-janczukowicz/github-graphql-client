package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubRepositoryRefsFilter(
        @Nullable GitHubOrderDirection direction,
        @Nullable GitHubRefOrder orderBy,
        @Nullable String query) {}
