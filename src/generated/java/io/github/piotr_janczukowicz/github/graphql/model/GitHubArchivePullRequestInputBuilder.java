package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubArchivePullRequestInputBuilder {

    private String clientMutationId;
    private String pullRequestId;

    private GitHubArchivePullRequestInputBuilder() {}

    public static GitHubArchivePullRequestInputBuilder builder() {
        return new GitHubArchivePullRequestInputBuilder();
    }

    public static GitHubArchivePullRequestInputBuilder builder(final GitHubArchivePullRequestInput from) {
        return new GitHubArchivePullRequestInputBuilder()
                .clientMutationId(from.clientMutationId())
                .pullRequestId(from.pullRequestId());
    }

    public GitHubArchivePullRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubArchivePullRequestInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubArchivePullRequestInput build() {
        return new GitHubArchivePullRequestInput(clientMutationId, pullRequestId);
    }
}
