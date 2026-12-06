package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubProjectV2RepositoriesFilter(@Nullable GitHubRepositoryOrder orderBy) {}
