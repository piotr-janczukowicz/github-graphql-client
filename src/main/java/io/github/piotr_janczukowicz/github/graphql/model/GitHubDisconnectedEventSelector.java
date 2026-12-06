package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDisconnectedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    String id();

    boolean isCrossRepository();

    <R extends @Nullable Object> R source(Function<GitHubReferencedSubjectSelector, R> selection);

    <R extends @Nullable Object> R subject(Function<GitHubReferencedSubjectSelector, R> selection);
}
