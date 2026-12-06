package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRequestCopilotCodeReviewPayloadSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    @Nullable String clientMutationId();

    @Nullable GitHubCopilotCodeReviewRequestReason failureReason();

    <R extends @Nullable Object> @Nullable R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R reviewRequest(Function<GitHubReviewRequestSelector, R> selection);

    @Nullable Boolean success();
}
