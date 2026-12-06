package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCreatedPullRequestContributionSelector {

    boolean isRestricted();

    Instant occurredAt();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    String resourcePath();

    String url();

    <R extends @Nullable Object> R user(Function<GitHubUserSelector, R> selection);
}
