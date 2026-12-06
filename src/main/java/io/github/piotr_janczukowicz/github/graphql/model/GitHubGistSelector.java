package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubGistSelector {

    <R extends @Nullable Object> Connection<R> comments(
            Paging paging, Function<GitHubGistCommentSelector, R> selection);

    Instant createdAt();

    @Nullable String description();

    <R extends @Nullable Object> List<R> files(
            GitHubGistFilesFilter filter, Function<GitHubGistFileSelector, R> selection);

    <R extends @Nullable Object> List<R> files(Function<GitHubGistFileSelector, R> selection);

    <R extends @Nullable Object> Connection<R> forks(
            Paging paging, GitHubGistForksFilter filter, Function<GitHubGistSelector, R> selection);

    <R extends @Nullable Object> Connection<R> forks(Paging paging, Function<GitHubGistSelector, R> selection);

    String id();

    boolean isFork();

    boolean isPublic();

    String name();

    <R extends @Nullable Object> @Nullable R owner(Function<GitHubRepositoryOwnerSelector, R> selection);

    @Nullable Instant pushedAt();

    String resourcePath();

    int stargazerCount();

    <R extends @Nullable Object> Connection<R> stargazers(
            Paging paging, GitHubGistStargazersFilter filter, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> stargazers(Paging paging, Function<GitHubUserSelector, R> selection);

    Instant updatedAt();

    String url();

    boolean viewerHasStarred();
}
