package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubAccessUserNamespaceRepositoryPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable Instant expiresAt();

    <R extends @Nullable Object> @Nullable R repository(Function<GitHubRepositorySelector, R> selection);
}
