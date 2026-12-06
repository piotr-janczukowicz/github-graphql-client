package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDependabotUpdateSelector {

    <R extends @Nullable Object> @Nullable R error(Function<GitHubDependabotUpdateErrorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);
}
