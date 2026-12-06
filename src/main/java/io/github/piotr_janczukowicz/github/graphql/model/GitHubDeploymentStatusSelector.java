package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDeploymentStatusSelector {

    Instant createdAt();

    <R extends @Nullable Object> R creator(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> R deployment(Function<GitHubDeploymentSelector, R> selection);

    @Nullable String description();

    @Nullable String environment();

    @Nullable String environmentUrl();

    String id();

    @Nullable String logUrl();

    GitHubDeploymentStatusState state();

    Instant updatedAt();
}
