package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitHubAddProjectCardPayloadSelector {

    <R extends @Nullable Object> @Nullable R cardEdge(Function<GitHubProjectCardEdgeSelector, R> selection);

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R projectColumn(Function<GitHubProjectColumnSelector, R> selection);
}
