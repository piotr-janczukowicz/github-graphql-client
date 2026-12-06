package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMergeQueueParametersInputBuilder {

    private Integer checkResponseTimeoutMinutes;
    private GitHubMergeQueueGroupingStrategy groupingStrategy;
    private Integer maxEntriesToBuild;
    private Integer maxEntriesToMerge;
    private GitHubMergeQueueMergeMethod mergeMethod;
    private Integer minEntriesToMerge;
    private Integer minEntriesToMergeWaitMinutes;

    private GitHubMergeQueueParametersInputBuilder() {}

    public static GitHubMergeQueueParametersInputBuilder builder() {
        return new GitHubMergeQueueParametersInputBuilder();
    }

    public static GitHubMergeQueueParametersInputBuilder builder(final GitHubMergeQueueParametersInput from) {
        return new GitHubMergeQueueParametersInputBuilder()
                .checkResponseTimeoutMinutes(from.checkResponseTimeoutMinutes())
                .groupingStrategy(from.groupingStrategy())
                .maxEntriesToBuild(from.maxEntriesToBuild())
                .maxEntriesToMerge(from.maxEntriesToMerge())
                .mergeMethod(from.mergeMethod())
                .minEntriesToMerge(from.minEntriesToMerge())
                .minEntriesToMergeWaitMinutes(from.minEntriesToMergeWaitMinutes());
    }

    public GitHubMergeQueueParametersInputBuilder checkResponseTimeoutMinutes(final Integer checkResponseTimeoutMinutes) {
        this.checkResponseTimeoutMinutes = checkResponseTimeoutMinutes;
        return this;
    }

    public GitHubMergeQueueParametersInputBuilder groupingStrategy(final GitHubMergeQueueGroupingStrategy groupingStrategy) {
        this.groupingStrategy = groupingStrategy;
        return this;
    }

    public GitHubMergeQueueParametersInputBuilder maxEntriesToBuild(final Integer maxEntriesToBuild) {
        this.maxEntriesToBuild = maxEntriesToBuild;
        return this;
    }

    public GitHubMergeQueueParametersInputBuilder maxEntriesToMerge(final Integer maxEntriesToMerge) {
        this.maxEntriesToMerge = maxEntriesToMerge;
        return this;
    }

    public GitHubMergeQueueParametersInputBuilder mergeMethod(final GitHubMergeQueueMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubMergeQueueParametersInputBuilder minEntriesToMerge(final Integer minEntriesToMerge) {
        this.minEntriesToMerge = minEntriesToMerge;
        return this;
    }

    public GitHubMergeQueueParametersInputBuilder minEntriesToMergeWaitMinutes(final Integer minEntriesToMergeWaitMinutes) {
        this.minEntriesToMergeWaitMinutes = minEntriesToMergeWaitMinutes;
        return this;
    }

    public GitHubMergeQueueParametersInput build() {
        return new GitHubMergeQueueParametersInput(checkResponseTimeoutMinutes, groupingStrategy, maxEntriesToBuild, maxEntriesToMerge, mergeMethod, minEntriesToMerge, minEntriesToMergeWaitMinutes);
    }
}
