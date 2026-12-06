package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubReviewRequestSelector {

    boolean asCodeOwner();

    @Nullable Integer databaseId();

    String id();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R requestedReviewer(Function<GitHubRequestedReviewerSelector, R> selection);
}
