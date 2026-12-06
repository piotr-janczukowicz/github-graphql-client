package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubAddCommentPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R commentEdge(Function<GitHubIssueCommentEdgeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R subject(Function<GitHubNodeSelector, R> selection);

    <R extends @Nullable Object> @Nullable R timelineEdge(Function<GitHubIssueTimelineItemEdgeSelector, R> selection);
}
