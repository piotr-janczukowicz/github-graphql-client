package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPullRequestReviewCommentEdgeSelector {

    String cursor();

    <R extends @Nullable Object> @Nullable R node(Function<GitHubPullRequestReviewCommentSelector, R> selection);
}
