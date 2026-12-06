package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubHovercardContextSelector {

    String message();

    String octicon();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
