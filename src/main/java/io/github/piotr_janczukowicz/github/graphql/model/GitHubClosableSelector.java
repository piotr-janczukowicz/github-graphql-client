package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubClosableSelector {

    boolean closed();

    @Nullable Instant closedAt();

    boolean viewerCanClose();

    boolean viewerCanReopen();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
