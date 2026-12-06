package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubRepositoryDependencyGraphManifestsFilter(
        @Nullable String dependenciesAfter,
        @Nullable Integer dependenciesFirst,
        @Nullable Boolean withDependencies) {}
