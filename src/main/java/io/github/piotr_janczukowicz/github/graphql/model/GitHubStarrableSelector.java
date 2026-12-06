package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubStarrableSelector {

    String id();

    int stargazerCount();

    <R extends @Nullable Object> Connection<R> stargazers(
            Paging paging, GitHubStarrableStargazersFilter filter, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> stargazers(Paging paging, Function<GitHubUserSelector, R> selection);

    boolean viewerHasStarred();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
