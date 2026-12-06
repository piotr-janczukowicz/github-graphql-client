package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDiscussionCategorySelector {

    Instant createdAt();

    @Nullable String description();

    String emoji();

    String emojiHTML();

    String id();

    boolean isAnswerable();

    String name();

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String slug();

    Instant updatedAt();
}
