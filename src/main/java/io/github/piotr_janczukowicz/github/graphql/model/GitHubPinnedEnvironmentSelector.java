package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPinnedEnvironmentSelector {

    Instant createdAt();

    @Nullable Integer databaseId();

    <R extends @Nullable Object> R environment(Function<GitHubEnvironmentSelector, R> selection);

    String id();

    int position();

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);
}
