package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReopenPullRequestInputBuilder {

    private String clientMutationId;
    private String pullRequestId;

    private GitHubReopenPullRequestInputBuilder() {}

    public static GitHubReopenPullRequestInputBuilder builder() {
        return new GitHubReopenPullRequestInputBuilder();
    }

    public static GitHubReopenPullRequestInputBuilder builder(final GitHubReopenPullRequestInput from) {
        return new GitHubReopenPullRequestInputBuilder()
                .clientMutationId(from.clientMutationId())
                .pullRequestId(from.pullRequestId());
    }

    public GitHubReopenPullRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubReopenPullRequestInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubReopenPullRequestInput build() {
        return new GitHubReopenPullRequestInput(clientMutationId, pullRequestId);
    }
}
