package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCheckRunSelector {

    <R extends @Nullable Object> Connection<R> annotations(
            Paging paging, Function<GitHubCheckAnnotationSelector, R> selection);

    <R extends @Nullable Object> R checkSuite(Function<GitHubCheckSuiteSelector, R> selection);

    @Nullable Instant completedAt();

    @Nullable GitHubCheckConclusionState conclusion();

    @Nullable Integer databaseId();

    <R extends @Nullable Object> @Nullable R deployment(Function<GitHubDeploymentSelector, R> selection);

    @Nullable String detailsUrl();

    @Nullable String externalId();

    String id();

    boolean isRequired(GitHubCheckRunIsRequiredFilter filter);

    boolean isRequired();

    String name();

    <R extends @Nullable Object> @Nullable R pendingDeploymentRequest(
            Function<GitHubDeploymentRequestSelector, R> selection);

    String permalink();

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    @Nullable Instant startedAt();

    GitHubCheckStatusState status();

    <R extends @Nullable Object> Connection<R> steps(
            Paging paging, GitHubCheckRunStepsFilter filter, Function<GitHubCheckStepSelector, R> selection);

    <R extends @Nullable Object> Connection<R> steps(Paging paging, Function<GitHubCheckStepSelector, R> selection);

    @Nullable String summary();

    @Nullable String text();

    @Nullable String title();

    String url();
}
