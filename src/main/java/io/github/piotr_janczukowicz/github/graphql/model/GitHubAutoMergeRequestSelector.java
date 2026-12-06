package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubAutoMergeRequestSelector {

    @Nullable String authorEmail();

    @Nullable String commitBody();

    @Nullable String commitHeadline();

    @Nullable Instant enabledAt();

    <R extends @Nullable Object> @Nullable R enabledBy(Function<GitHubActorSelector, R> selection);

    GitHubPullRequestMergeMethod mergeMethod();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);
}
