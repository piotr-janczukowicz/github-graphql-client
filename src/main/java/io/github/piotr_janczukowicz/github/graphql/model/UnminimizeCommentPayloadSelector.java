package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface UnminimizeCommentPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R unminimizedComment(Function<MinimizableSelector, R> selection);
}
