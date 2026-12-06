package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubAddPullRequestReviewCommentPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R comment(Function<GitHubPullRequestReviewCommentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R commentEdge(
            Function<GitHubPullRequestReviewCommentEdgeSelector, R> selection);
}
