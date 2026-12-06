package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubAutomaticBaseChangeSucceededEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    String id();

    String newBase();

    String oldBase();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);
}
