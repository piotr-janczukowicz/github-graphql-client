package io.github.piotr_janczukowicz.github.graphql.model;

import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface ProjectV2WorkflowSelector {

    Instant createdAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    boolean enabled();

    @Nullable BigInteger fullDatabaseId();

    String id();

    String name();

    int number();

    <R> R project(Function<ProjectV2Selector, R> selection);

    Instant updatedAt();
}
