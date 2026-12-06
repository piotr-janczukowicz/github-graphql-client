package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUserContentEditSelector {

    Instant createdAt();

    @Nullable Instant deletedAt();

    <R extends @Nullable Object> @Nullable R deletedBy(Function<GitHubActorSelector, R> selection);

    @Nullable String diff();

    Instant editedAt();

    <R extends @Nullable Object> @Nullable R editor(Function<GitHubActorSelector, R> selection);

    String id();

    Instant updatedAt();
}
