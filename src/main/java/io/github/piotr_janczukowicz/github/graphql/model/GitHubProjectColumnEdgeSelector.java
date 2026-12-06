package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitHubProjectColumnEdgeSelector {

    String cursor();

    <R extends @Nullable Object> @Nullable R node(Function<GitHubProjectColumnSelector, R> selection);
}
