package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCheckSuiteSelector {

    <R extends @Nullable Object> @Nullable R app(Function<GitHubAppSelector, R> selection);

    <R extends @Nullable Object> @Nullable R branch(Function<GitHubRefSelector, R> selection);

    <R extends @Nullable Object> Connection<R> checkRuns(
            Paging paging, GitHubCheckSuiteCheckRunsFilter filter, Function<GitHubCheckRunSelector, R> selection);

    <R extends @Nullable Object> Connection<R> checkRuns(Paging paging, Function<GitHubCheckRunSelector, R> selection);

    <R extends @Nullable Object> R commit(Function<GitHubCommitSelector, R> selection);

    @Nullable GitHubCheckConclusionState conclusion();

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitHubUserSelector, R> selection);

    @Nullable Integer databaseId();

    String id();

    <R extends @Nullable Object> Connection<R> matchingPullRequests(
            Paging paging,
            GitHubCheckSuiteMatchingPullRequestsFilter filter,
            Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> matchingPullRequests(
            Paging paging, Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R push(Function<GitHubPushSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    GitHubCheckStatusState status();

    Instant updatedAt();

    String url();

    <R extends @Nullable Object> @Nullable R workflowRun(Function<GitHubWorkflowRunSelector, R> selection);
}
