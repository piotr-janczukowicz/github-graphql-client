package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface AddLabelsToLabelablePayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R labelable(Function<LabelableSelector, R> selection);
}
