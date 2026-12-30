package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetPullRequestStatusInputBuilder {

    private String clientMutationId;
    private String pullRequestId;
    private String statusId;

    private GitHubSetPullRequestStatusInputBuilder() {}

    public static GitHubSetPullRequestStatusInputBuilder builder() {
        return new GitHubSetPullRequestStatusInputBuilder();
    }

    public static GitHubSetPullRequestStatusInputBuilder builder(final GitHubSetPullRequestStatusInput from) {
        return new GitHubSetPullRequestStatusInputBuilder()
                .clientMutationId(from.clientMutationId())
                .pullRequestId(from.pullRequestId())
                .statusId(from.statusId());
    }

    public GitHubSetPullRequestStatusInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubSetPullRequestStatusInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubSetPullRequestStatusInputBuilder statusId(final String statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitHubSetPullRequestStatusInput build() {
        return new GitHubSetPullRequestStatusInput(clientMutationId, pullRequestId, statusId);
    }
}
