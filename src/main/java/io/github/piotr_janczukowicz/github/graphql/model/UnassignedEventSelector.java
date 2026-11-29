package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface UnassignedEventSelector {

    <R> @Nullable R actor(Function<ActorSelector, R> selection);

    <R> R assignable(Function<AssignableSelector, R> selection);

    <R> @Nullable R assignee(Function<AssigneeSelector, R> selection);

    Instant createdAt();

    String id();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R user(Function<UserSelector, R> selection);
}
