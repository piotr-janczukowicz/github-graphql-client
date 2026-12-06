package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitHubAddProjectColumnPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R columnEdge(Function<GitHubProjectColumnEdgeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R project(Function<GitHubProjectSelector, R> selection);
}
