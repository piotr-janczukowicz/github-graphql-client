package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCrossReferencedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    String id();

    boolean isCrossRepository();

    Instant referencedAt();

    String resourcePath();

    <R extends @Nullable Object> R source(Function<GitHubReferencedSubjectSelector, R> selection);

    <R extends @Nullable Object> R target(Function<GitHubReferencedSubjectSelector, R> selection);

    String url();

    boolean willCloseTarget();
}
