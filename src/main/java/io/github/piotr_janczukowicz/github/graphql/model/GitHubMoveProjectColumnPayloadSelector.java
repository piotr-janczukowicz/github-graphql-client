package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitHubMoveProjectColumnPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R columnEdge(Function<GitHubProjectColumnEdgeSelector, R> selection);
}
