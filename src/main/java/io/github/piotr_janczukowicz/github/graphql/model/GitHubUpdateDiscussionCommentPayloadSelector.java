package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateDiscussionCommentPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R comment(Function<GitHubDiscussionCommentSelector, R> selection);
}
