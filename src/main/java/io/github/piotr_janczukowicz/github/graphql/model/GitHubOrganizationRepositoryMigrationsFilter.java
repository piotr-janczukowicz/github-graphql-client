package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubOrganizationRepositoryMigrationsFilter(
        @Nullable GitHubRepositoryMigrationOrder orderBy,
        @Nullable String repositoryName,
        @Nullable GitHubMigrationState state) {}
