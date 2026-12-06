package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitHubMoveProjectCardPayloadSelector {

    <R extends @Nullable Object> @Nullable R cardEdge(Function<GitHubProjectCardEdgeSelector, R> selection);

    @Nullable String clientMutationId();
}
