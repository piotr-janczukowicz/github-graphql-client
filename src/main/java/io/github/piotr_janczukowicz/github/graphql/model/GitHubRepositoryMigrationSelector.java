package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryMigrationSelector {

    boolean continueOnError();

    Instant createdAt();

    @Nullable String databaseId();

    @Nullable String failureReason();

    String id();

    @Nullable String migrationLogUrl();

    <R extends @Nullable Object> R migrationSource(Function<GitHubMigrationSourceSelector, R> selection);

    String repositoryName();

    String sourceUrl();

    GitHubMigrationState state();

    int warningsCount();
}
