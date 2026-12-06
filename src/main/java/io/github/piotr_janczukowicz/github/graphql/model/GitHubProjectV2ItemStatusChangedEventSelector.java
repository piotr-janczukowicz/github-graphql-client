package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2ItemStatusChangedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    String id();

    String previousStatus();

    <R extends @Nullable Object> @Nullable R project(Function<GitHubProjectV2Selector, R> selection);

    String status();

    boolean wasAutomated();
}
