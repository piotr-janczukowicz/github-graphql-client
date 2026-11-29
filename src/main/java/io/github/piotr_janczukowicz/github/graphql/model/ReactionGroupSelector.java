package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.github.graphql.Page;
import io.github.piotr_janczukowicz.github.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface ReactionGroupSelector {

    ReactionContent content();

    @Nullable Instant createdAt();

    <R> Page<R> reactors(Paging paging, Function<ReactorSelector, R> selection);

    <R> R subject(Function<ReactableSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> users(Paging paging, Function<UserSelector, R> selection);

    boolean viewerHasReacted();
}
