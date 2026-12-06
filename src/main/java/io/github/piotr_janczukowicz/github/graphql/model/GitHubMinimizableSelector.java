package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubMinimizableSelector {

    boolean isMinimized();

    @Nullable String minimizedReason();

    boolean viewerCanMinimize();

    boolean viewerCanUnminimize();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
