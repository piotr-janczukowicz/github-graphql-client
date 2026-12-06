package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDismissPullRequestReviewPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R pullRequestReview(Function<GitHubPullRequestReviewSelector, R> selection);
}
