package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdatePullRequestBranchInputBuilder {

    private String clientMutationId;
    private String expectedHeadOid;
    private String pullRequestId;
    private GitHubPullRequestBranchUpdateMethod updateMethod;

    private GitHubUpdatePullRequestBranchInputBuilder() {}

    public static GitHubUpdatePullRequestBranchInputBuilder builder() {
        return new GitHubUpdatePullRequestBranchInputBuilder();
    }

    public static GitHubUpdatePullRequestBranchInputBuilder builder(final GitHubUpdatePullRequestBranchInput from) {
        return new GitHubUpdatePullRequestBranchInputBuilder()
                .clientMutationId(from.clientMutationId())
                .expectedHeadOid(from.expectedHeadOid())
                .pullRequestId(from.pullRequestId())
                .updateMethod(from.updateMethod());
    }

    public GitHubUpdatePullRequestBranchInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdatePullRequestBranchInputBuilder expectedHeadOid(final String expectedHeadOid) {
        this.expectedHeadOid = expectedHeadOid;
        return this;
    }

    public GitHubUpdatePullRequestBranchInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubUpdatePullRequestBranchInputBuilder updateMethod(final GitHubPullRequestBranchUpdateMethod updateMethod) {
        this.updateMethod = updateMethod;
        return this;
    }

    public GitHubUpdatePullRequestBranchInput build() {
        return new GitHubUpdatePullRequestBranchInput(clientMutationId, expectedHeadOid, pullRequestId, updateMethod);
    }
}
