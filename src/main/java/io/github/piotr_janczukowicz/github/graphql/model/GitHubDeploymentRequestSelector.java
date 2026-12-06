package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDeploymentRequestSelector {

    boolean currentUserCanApprove();

    <R extends @Nullable Object> R environment(Function<GitHubEnvironmentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reviewers(
            Paging paging, Function<GitHubDeploymentReviewerSelector, R> selection);

    int waitTimer();

    @Nullable Instant waitTimerStartedAt();
}
