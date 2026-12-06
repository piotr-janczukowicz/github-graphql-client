package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubBaseRefChangedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    String currentRefName();

    @Nullable Integer databaseId();

    String id();

    String previousRefName();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);
}
