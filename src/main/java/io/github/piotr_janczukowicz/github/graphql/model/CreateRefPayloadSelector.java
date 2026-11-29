package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface CreateRefPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R ref(Function<RefSelector, R> selection);
}
