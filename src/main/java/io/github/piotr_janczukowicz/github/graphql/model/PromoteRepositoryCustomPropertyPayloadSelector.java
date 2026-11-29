package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface PromoteRepositoryCustomPropertyPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R repositoryCustomProperty(Function<RepositoryCustomPropertySelector, R> selection);
}
