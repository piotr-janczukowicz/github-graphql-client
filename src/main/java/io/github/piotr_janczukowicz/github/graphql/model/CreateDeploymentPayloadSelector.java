package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface CreateDeploymentPayloadSelector {

    @Nullable Boolean autoMerged();

    @Nullable String clientMutationId();

    <R> @Nullable R deployment(Function<DeploymentSelector, R> selection);
}
