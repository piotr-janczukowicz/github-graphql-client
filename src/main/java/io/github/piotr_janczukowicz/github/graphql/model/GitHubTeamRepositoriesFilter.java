package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubTeamRepositoriesFilter(
        @Nullable GitHubTeamRepositoryOrder orderBy,
        @Nullable String query) {}
