package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCommentDeletedEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    @Nullable Integer databaseId();

    <R extends @Nullable Object> @Nullable R deletedCommentAuthor(Function<GitHubActorSelector, R> selection);

    String id();
}
