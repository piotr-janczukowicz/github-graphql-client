package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPullRequestRevisionMarkerSelector {

    Instant createdAt();

    <R extends @Nullable Object> R lastSeenCommit(Function<GitHubCommitSelector, R> selection);

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);
}
