package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubComparisonSelector {

    int aheadBy();

    <R extends @Nullable Object> R baseTarget(Function<GitHubGitObjectSelector, R> selection);

    int behindBy();

    <R extends @Nullable Object> Connection<R> commits(Paging paging, Function<GitHubCommitSelector, R> selection);

    <R extends @Nullable Object> R headTarget(Function<GitHubGitObjectSelector, R> selection);

    String id();

    GitHubComparisonStatus status();
}
