package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitHubPublicKeySelector {

    @Nullable Instant accessedAt();

    @Nullable Instant createdAt();

    String fingerprint();

    String id();

    @Nullable Boolean isReadOnly();

    String key();

    @Nullable Instant updatedAt();
}
