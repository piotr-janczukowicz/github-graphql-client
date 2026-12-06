package io.github.piotr_janczukowicz.github.graphql.model;

import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2StatusUpdateSelector {

    @Nullable String body();

    @Nullable String bodyHTML();

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitHubActorSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    @Nullable BigInteger fullDatabaseId();

    String id();

    <R extends @Nullable Object> R project(Function<GitHubProjectV2Selector, R> selection);

    @Nullable LocalDate startDate();

    @Nullable GitHubProjectV2StatusUpdateStatus status();

    @Nullable LocalDate targetDate();

    Instant updatedAt();
}
