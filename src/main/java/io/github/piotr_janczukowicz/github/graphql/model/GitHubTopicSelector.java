package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubTopicSelector {

    String id();

    String name();

    <R extends @Nullable Object> List<R> relatedTopics(
            GitHubTopicRelatedTopicsFilter filter, Function<GitHubTopicSelector, R> selection);

    <R extends @Nullable Object> List<R> relatedTopics(Function<GitHubTopicSelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositories(
            Paging paging, GitHubTopicRepositoriesFilter filter, Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> repositories(
            Paging paging, Function<GitHubRepositorySelector, R> selection);

    int stargazerCount();

    <R extends @Nullable Object> Connection<R> stargazers(
            Paging paging, GitHubTopicStargazersFilter filter, Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> Connection<R> stargazers(Paging paging, Function<GitHubUserSelector, R> selection);

    boolean viewerHasStarred();
}
