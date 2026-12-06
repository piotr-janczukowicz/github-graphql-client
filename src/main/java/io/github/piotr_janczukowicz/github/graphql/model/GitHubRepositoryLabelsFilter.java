package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubRepositoryLabelsFilter(
        @Nullable GitHubLabelOrder orderBy, @Nullable String query) {}
