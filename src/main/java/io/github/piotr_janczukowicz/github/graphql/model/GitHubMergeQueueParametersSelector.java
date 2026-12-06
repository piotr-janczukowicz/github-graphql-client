package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubMergeQueueParametersSelector {

    int checkResponseTimeoutMinutes();

    GitHubMergeQueueGroupingStrategy groupingStrategy();

    int maxEntriesToBuild();

    int maxEntriesToMerge();

    GitHubMergeQueueMergeMethod mergeMethod();

    int minEntriesToMerge();

    int minEntriesToMergeWaitMinutes();
}
