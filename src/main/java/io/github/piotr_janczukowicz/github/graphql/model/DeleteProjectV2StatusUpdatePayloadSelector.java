package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface DeleteProjectV2StatusUpdatePayloadSelector {

    @Nullable String clientMutationId();

    @Nullable String deletedStatusUpdateId();

    <R> @Nullable R projectV2(Function<ProjectV2Selector, R> selection);
}
