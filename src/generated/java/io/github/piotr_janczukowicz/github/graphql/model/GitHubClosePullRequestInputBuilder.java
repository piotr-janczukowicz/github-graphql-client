package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubClosePullRequestInputBuilder {

    private String clientMutationId;
    private String pullRequestId;

    private GitHubClosePullRequestInputBuilder() {}

    public static GitHubClosePullRequestInputBuilder builder() {
        return new GitHubClosePullRequestInputBuilder();
    }

    public static GitHubClosePullRequestInputBuilder builder(final GitHubClosePullRequestInput from) {
        return new GitHubClosePullRequestInputBuilder()
                .clientMutationId(from.clientMutationId())
                .pullRequestId(from.pullRequestId());
    }

    public GitHubClosePullRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubClosePullRequestInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubClosePullRequestInput build() {
        return new GitHubClosePullRequestInput(clientMutationId, pullRequestId);
    }
}
