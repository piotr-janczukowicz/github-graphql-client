package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCreateProjectV2StatusUpdatePayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R statusUpdate(Function<GitHubProjectV2StatusUpdateSelector, R> selection);
}
