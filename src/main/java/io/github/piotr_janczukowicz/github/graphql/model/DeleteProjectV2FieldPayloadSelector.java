package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface DeleteProjectV2FieldPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R projectV2Field(Function<ProjectV2FieldConfigurationSelector, R> selection);
}
