package io.github.piotr_janczukowicz.github.graphql.model;

import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2WorkflowSelector {

    Instant createdAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    boolean enabled();

    @Nullable BigInteger fullDatabaseId();

    String id();

    String name();

    int number();

    <R extends @Nullable Object> R project(Function<GitHubProjectV2Selector, R> selection);

    Instant updatedAt();
}
