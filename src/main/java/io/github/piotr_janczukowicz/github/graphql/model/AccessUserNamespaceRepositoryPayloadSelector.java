package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface AccessUserNamespaceRepositoryPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable Instant expiresAt();

    <R> @Nullable R repository(Function<RepositorySelector, R> selection);
}
