package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUnassignedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> R assignable(Function<GitHubAssignableSelector, R> selection);

    <R extends @Nullable Object> @Nullable R assignee(Function<GitHubAssigneeSelector, R> selection);

    Instant createdAt();

    String id();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R user(Function<GitHubUserSelector, R> selection);
}
