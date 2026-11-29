package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface ProjectCardEdgeSelector {

    String cursor();

    <R> @Nullable R node(Function<ProjectCardSelector, R> selection);
}
