package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnarchivePullRequestInputBuilder {

    private String clientMutationId;
    private String pullRequestId;

    private GitHubUnarchivePullRequestInputBuilder() {}

    public static GitHubUnarchivePullRequestInputBuilder builder() {
        return new GitHubUnarchivePullRequestInputBuilder();
    }

    public static GitHubUnarchivePullRequestInputBuilder builder(final GitHubUnarchivePullRequestInput from) {
        return new GitHubUnarchivePullRequestInputBuilder()
                .clientMutationId(from.clientMutationId())
                .pullRequestId(from.pullRequestId());
    }

    public GitHubUnarchivePullRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnarchivePullRequestInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubUnarchivePullRequestInput build() {
        return new GitHubUnarchivePullRequestInput(clientMutationId, pullRequestId);
    }
}
