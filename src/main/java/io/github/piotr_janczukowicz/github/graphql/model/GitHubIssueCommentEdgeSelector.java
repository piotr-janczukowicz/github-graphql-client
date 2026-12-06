package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueCommentEdgeSelector {

    String cursor();

    <R extends @Nullable Object> @Nullable R node(Function<GitHubIssueCommentSelector, R> selection);
}
