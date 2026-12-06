package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDeploymentSelector {

    <R extends @Nullable Object> @Nullable R commit(Function<GitHubCommitSelector, R> selection);

    String commitOid();

    Instant createdAt();

    <R extends @Nullable Object> R creator(Function<GitHubActorSelector, R> selection);

    @Nullable Integer databaseId();

    @Nullable String description();

    @Nullable String environment();

    String id();

    @Nullable String latestEnvironment();

    <R extends @Nullable Object> @Nullable R latestStatus(Function<GitHubDeploymentStatusSelector, R> selection);

    @Nullable String originalEnvironment();

    @Nullable String payload();

    <R extends @Nullable Object> @Nullable R ref(Function<GitHubRefSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    @Nullable GitHubDeploymentState state();

    <R extends @Nullable Object> Connection<R> statuses(
            Paging paging, Function<GitHubDeploymentStatusSelector, R> selection);

    @Nullable String task();

    Instant updatedAt();
}
