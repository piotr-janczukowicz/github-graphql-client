package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface GitHubUpdateProjectColumnPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R projectColumn(Function<GitHubProjectColumnSelector, R> selection);
}
