package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubMinimizeCommentPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R minimizedComment(Function<GitHubMinimizableSelector, R> selection);
}
