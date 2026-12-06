package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryOwnerSelector {

    String avatarUrl(GitHubRepositoryOwnerAvatarUrlFilter filter);

    String avatarUrl();

    String id();

    String login();

    <R extends @Nullable Object> Connection<R> repositories(
            Paging paging,
            GitHubRepositoryOwnerRepositoriesFilter filter,
            Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositories(
            Paging paging, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R repository(
            String name, GitHubRepositoryOwnerRepositoryFilter filter, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R repository(String name, Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    String url();

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
