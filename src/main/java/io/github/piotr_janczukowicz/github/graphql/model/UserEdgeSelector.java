package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface UserEdgeSelector {

    String cursor();

    <R> @Nullable R node(Function<UserSelector, R> selection);
}
