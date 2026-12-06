package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDeleteProjectV2PayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R projectV2(Function<GitHubProjectV2Selector, R> selection);
}
