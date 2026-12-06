package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubReorderEnvironmentPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R environment(Function<GitHubEnvironmentSelector, R> selection);
}
