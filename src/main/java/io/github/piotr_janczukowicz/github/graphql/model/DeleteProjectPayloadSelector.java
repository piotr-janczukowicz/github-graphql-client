package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
public interface DeleteProjectPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R owner(Function<ProjectOwnerSelector, R> selection);
}
