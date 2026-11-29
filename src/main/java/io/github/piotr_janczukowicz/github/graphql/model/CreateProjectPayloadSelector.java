package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface CreateProjectPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R project(Function<ProjectSelector, R> selection);
}
