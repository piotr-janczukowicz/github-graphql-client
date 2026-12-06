package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubConvertPullRequestToDraftInputBuilder {

    private String clientMutationId;
    private String pullRequestId;

    private GitHubConvertPullRequestToDraftInputBuilder() {}

    public static GitHubConvertPullRequestToDraftInputBuilder builder() {
        return new GitHubConvertPullRequestToDraftInputBuilder();
    }

    public static GitHubConvertPullRequestToDraftInputBuilder builder(final GitHubConvertPullRequestToDraftInput from) {
        return new GitHubConvertPullRequestToDraftInputBuilder()
                .clientMutationId(from.clientMutationId())
                .pullRequestId(from.pullRequestId());
    }

    public GitHubConvertPullRequestToDraftInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubConvertPullRequestToDraftInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubConvertPullRequestToDraftInput build() {
        return new GitHubConvertPullRequestToDraftInput(clientMutationId, pullRequestId);
    }
}
