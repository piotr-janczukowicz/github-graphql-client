package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubMannequinSelector {

    String avatarUrl(GitHubMannequinAvatarUrlFilter filter);

    String avatarUrl();

    <R extends @Nullable Object> @Nullable R claimant(Function<GitHubUserSelector, R> selection);

    Instant createdAt();

    @Nullable Integer databaseId();

    @Nullable String email();

    String id();

    String login();

    @Nullable String name();

    String resourcePath();

    Instant updatedAt();

    String url();
}
