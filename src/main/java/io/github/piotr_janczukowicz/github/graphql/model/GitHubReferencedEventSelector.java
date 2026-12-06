package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubReferencedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R commit(Function<GitHubCommitSelector, R> selection);

    <R extends @Nullable Object> R commitRepository(Function<GitHubRepositorySelector, R> selection);

    Instant createdAt();

    String id();

    boolean isCrossRepository();

    boolean isDirectReference();

    <R extends @Nullable Object> R subject(Function<GitHubReferencedSubjectSelector, R> selection);
}
