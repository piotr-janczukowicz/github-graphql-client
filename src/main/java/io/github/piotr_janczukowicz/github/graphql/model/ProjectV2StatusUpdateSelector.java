package io.github.piotr_janczukowicz.github.graphql.model;

import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface ProjectV2StatusUpdateSelector {

    @Nullable String body();

    @Nullable String bodyHTML();

    Instant createdAt();

    <R> @Nullable R creator(Function<ActorSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    @Nullable BigInteger fullDatabaseId();

    String id();

    <R> R project(Function<ProjectV2Selector, R> selection);

    @Nullable LocalDate startDate();

    @Nullable ProjectV2StatusUpdateStatus status();

    @Nullable LocalDate targetDate();

    Instant updatedAt();
}
