package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCreateDeploymentPayloadSelector {

    @Nullable Boolean autoMerged();

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R deployment(Function<GitHubDeploymentSelector, R> selection);
}
