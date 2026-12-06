package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPullRequestCommitSelector {

    <R extends @Nullable Object> R commit(Function<GitHubCommitSelector, R> selection);

    String id();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    String resourcePath();

    String url();
}
