package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface MinimizableSelector {

    boolean isMinimized();

    @Nullable String minimizedReason();

    boolean viewerCanMinimize();

    boolean viewerCanUnminimize();

    <S, R> @Nullable R on(Class<S> type, Function<S, R> selection);
}
