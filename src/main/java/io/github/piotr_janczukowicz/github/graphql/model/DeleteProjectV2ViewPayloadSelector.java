package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface DeleteProjectV2ViewPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R projectV2View(Function<ProjectV2ViewSelector, R> selection);
}
