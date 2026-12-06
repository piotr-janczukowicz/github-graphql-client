package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubMergeQueueConfigurationSelector {

    @Nullable Integer checkResponseTimeout();

    @Nullable Integer maximumEntriesToBuild();

    @Nullable Integer maximumEntriesToMerge();

    @Nullable GitHubPullRequestMergeMethod mergeMethod();

    @Nullable GitHubMergeQueueMergingStrategy mergingStrategy();

    @Nullable Integer minimumEntriesToMerge();

    @Nullable Integer minimumEntriesToMergeWaitTime();
}
