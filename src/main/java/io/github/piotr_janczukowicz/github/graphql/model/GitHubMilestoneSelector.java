package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubMilestoneSelector {

    boolean closed();

    @Nullable Instant closedAt();

    int closedIssueCount();

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitHubActorSelector, R> selection);

    @Nullable String description();

    @Nullable String descriptionHTML();

    @Nullable Instant dueOn();

    String id();

    <R extends @Nullable Object> Connection<R> issues(
            Paging paging, GitHubMilestoneIssuesFilter filter, Function<GitHubIssueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> issues(Paging paging, Function<GitHubIssueSelector, R> selection);

    int number();

    int openIssueCount();

    double progressPercentage();

    <R extends @Nullable Object> Connection<R> pullRequests(
            Paging paging, GitHubMilestonePullRequestsFilter filter, Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> pullRequests(
            Paging paging, Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    GitHubMilestoneState state();

    String title();

    Instant updatedAt();

    String url();

    boolean viewerCanClose();

    boolean viewerCanReopen();
}
