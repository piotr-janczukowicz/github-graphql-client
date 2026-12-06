package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPullRequestCommitCommentThreadSelector {

    <R extends @Nullable Object> Connection<R> comments(
            Paging paging, Function<GitHubCommitCommentSelector, R> selection);

    <R extends @Nullable Object> R commit(Function<GitHubCommitSelector, R> selection);

    String id();

    @Nullable String path();

    @Nullable Integer position();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);
}
