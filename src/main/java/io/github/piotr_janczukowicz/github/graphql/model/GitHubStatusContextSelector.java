package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubStatusContextSelector {

    @Nullable String avatarUrl(GitHubStatusContextAvatarUrlFilter filter);

    @Nullable String avatarUrl();

    <R extends @Nullable Object> @Nullable R commit(Function<GitHubCommitSelector, R> selection);

    String context();

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitHubActorSelector, R> selection);

    @Nullable String description();

    String id();

    boolean isRequired(GitHubStatusContextIsRequiredFilter filter);

    boolean isRequired();

    GitHubStatusState state();

    @Nullable String targetUrl();

    Instant updatedAt();
}
