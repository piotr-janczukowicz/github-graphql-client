package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface MinimizeCommentPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R minimizedComment(Function<MinimizableSelector, R> selection);
}
