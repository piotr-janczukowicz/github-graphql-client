package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface ConvertedNoteToIssueEventSelector {

    <R> @Nullable R actor(Function<ActorSelector, R> selection);

    Instant createdAt();

    @Nullable Integer databaseId();

    String id();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R project(Function<ProjectSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R projectCard(Function<ProjectCardSelector, R> selection);

    String projectColumnName();
}
