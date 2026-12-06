package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubApproveDeploymentsPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> List<R> deployments(Function<GitHubDeploymentSelector, R> selection);
}
