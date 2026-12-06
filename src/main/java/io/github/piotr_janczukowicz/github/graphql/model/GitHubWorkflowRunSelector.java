package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubWorkflowRunSelector {

    <R extends @Nullable Object> R checkSuite(Function<GitHubCheckSuiteSelector, R> selection);

    Instant createdAt();

    @Nullable Integer databaseId();

    <R extends @Nullable Object> Connection<R> deploymentReviews(
            Paging paging, Function<GitHubDeploymentReviewSelector, R> selection);

    @Nullable String displayTitle();

    String event();

    <R extends @Nullable Object> @Nullable R file(Function<GitHubWorkflowRunFileSelector, R> selection);

    String id();

    <R extends @Nullable Object> Connection<R> pendingDeploymentRequests(
            Paging paging, Function<GitHubDeploymentRequestSelector, R> selection);

    String resourcePath();

    int runAttempt();

    int runNumber();

    Instant updatedAt();

    String url();

    <R extends @Nullable Object> R workflow(Function<GitHubWorkflowSelector, R> selection);
}
