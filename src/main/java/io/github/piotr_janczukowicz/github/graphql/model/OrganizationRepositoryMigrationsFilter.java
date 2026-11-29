package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record OrganizationRepositoryMigrationsFilter(
        @Nullable RepositoryMigrationOrder orderBy,
        @Nullable String repositoryName,
        @Nullable MigrationState state) {}
