package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCreateLabelPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R label(Function<GitHubLabelSelector, R> selection);
}
