package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface RemoveLabelsFromLabelablePayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R labelable(Function<LabelableSelector, R> selection);
}
