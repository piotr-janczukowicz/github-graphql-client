package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface MoveProjectColumnPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R columnEdge(Function<ProjectColumnEdgeSelector, R> selection);
}
