package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUnminimizeCommentPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R unminimizedComment(Function<GitHubMinimizableSelector, R> selection);
}
