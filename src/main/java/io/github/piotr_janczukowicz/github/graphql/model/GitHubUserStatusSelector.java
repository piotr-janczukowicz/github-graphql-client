package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUserStatusSelector {

    Instant createdAt();

    @Nullable String emoji();

    @Nullable String emojiHTML();

    @Nullable Instant expiresAt();

    String id();

    boolean indicatesLimitedAvailability();

    @Nullable String message();

    <R extends @Nullable Object> @Nullable R organization(Function<GitHubOrganizationSelector, R> selection);

    Instant updatedAt();

    <R extends @Nullable Object> R user(Function<GitHubUserSelector, R> selection);
}
