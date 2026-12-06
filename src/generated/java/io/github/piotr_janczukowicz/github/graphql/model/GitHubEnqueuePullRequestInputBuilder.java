package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnqueuePullRequestInputBuilder {

    private String clientMutationId;
    private String expectedHeadOid;
    private Boolean jump;
    private String pullRequestId;

    private GitHubEnqueuePullRequestInputBuilder() {}

    public static GitHubEnqueuePullRequestInputBuilder builder() {
        return new GitHubEnqueuePullRequestInputBuilder();
    }

    public static GitHubEnqueuePullRequestInputBuilder builder(final GitHubEnqueuePullRequestInput from) {
        return new GitHubEnqueuePullRequestInputBuilder()
                .clientMutationId(from.clientMutationId())
                .expectedHeadOid(from.expectedHeadOid())
                .jump(from.jump())
                .pullRequestId(from.pullRequestId());
    }

    public GitHubEnqueuePullRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubEnqueuePullRequestInputBuilder expectedHeadOid(final String expectedHeadOid) {
        this.expectedHeadOid = expectedHeadOid;
        return this;
    }

    public GitHubEnqueuePullRequestInputBuilder jump(final Boolean jump) {
        this.jump = jump;
        return this;
    }

    public GitHubEnqueuePullRequestInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubEnqueuePullRequestInput build() {
        return new GitHubEnqueuePullRequestInput(clientMutationId, expectedHeadOid, jump, pullRequestId);
    }
}
