package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface DeleteProjectColumnPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable String deletedColumnId();

    <R> @Nullable R project(Function<ProjectSelector, R> selection);
}
