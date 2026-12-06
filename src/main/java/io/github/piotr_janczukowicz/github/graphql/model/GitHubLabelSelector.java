package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubLabelSelector {

    String color();

    @Nullable Instant createdAt();

    @Nullable String description();

    String id();

    boolean isDefault();

    <R extends @Nullable Object> Connection<R> issues(
            Paging paging, GitHubLabelIssuesFilter filter, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issues(Paging paging, Function<GitHubIssueSelector, R> selection);

    String name();

    <R extends @Nullable Object> Connection<R> pullRequests(
            Paging paging, GitHubLabelPullRequestsFilter filter, Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pullRequests(
            Paging paging, Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    @Nullable Instant updatedAt();

    String url();
}
