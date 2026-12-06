package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPullRequestReviewEdgeSelector {

    String cursor();

    <R extends @Nullable Object> @Nullable R node(Function<GitHubPullRequestReviewSelector, R> selection);
}
