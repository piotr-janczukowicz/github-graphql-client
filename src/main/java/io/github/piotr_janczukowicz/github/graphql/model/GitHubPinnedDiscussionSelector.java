package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPinnedDiscussionSelector {

    Instant createdAt();

    @Nullable Integer databaseId();

    <R extends @Nullable Object> R discussion(Function<GitHubDiscussionSelector, R> selection);

    List<String> gradientStopColors();

    String id();

    GitHubPinnedDiscussionPattern pattern();

    <R extends @Nullable Object> R pinnedBy(Function<GitHubActorSelector, R> selection);

    @Nullable GitHubPinnedDiscussionGradient preconfiguredGradient();

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    Instant updatedAt();
}
