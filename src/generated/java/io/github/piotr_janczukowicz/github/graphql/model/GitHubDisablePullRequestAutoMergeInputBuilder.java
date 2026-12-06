package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDisablePullRequestAutoMergeInputBuilder {

    private String clientMutationId;
    private Boolean includeStack;
    private String pullRequestId;

    private GitHubDisablePullRequestAutoMergeInputBuilder() {}

    public static GitHubDisablePullRequestAutoMergeInputBuilder builder() {
        return new GitHubDisablePullRequestAutoMergeInputBuilder();
    }

    public static GitHubDisablePullRequestAutoMergeInputBuilder builder(final GitHubDisablePullRequestAutoMergeInput from) {
        return new GitHubDisablePullRequestAutoMergeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .includeStack(from.includeStack())
                .pullRequestId(from.pullRequestId());
    }

    public GitHubDisablePullRequestAutoMergeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDisablePullRequestAutoMergeInputBuilder includeStack(final Boolean includeStack) {
        this.includeStack = includeStack;
        return this;
    }

    public GitHubDisablePullRequestAutoMergeInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubDisablePullRequestAutoMergeInput build() {
        return new GitHubDisablePullRequestAutoMergeInput(clientMutationId, includeStack, pullRequestId);
    }
}
