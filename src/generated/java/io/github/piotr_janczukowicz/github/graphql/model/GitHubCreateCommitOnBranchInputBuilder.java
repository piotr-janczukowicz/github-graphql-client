package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCommitOnBranchInputBuilder {

    private GitHubCommittableBranch branch;
    private String clientMutationId;
    private String expectedHeadOid;
    private GitHubFileChanges fileChanges;
    private GitHubCommitMessage message;

    private GitHubCreateCommitOnBranchInputBuilder() {}

    public static GitHubCreateCommitOnBranchInputBuilder builder() {
        return new GitHubCreateCommitOnBranchInputBuilder();
    }

    public static GitHubCreateCommitOnBranchInputBuilder builder(final GitHubCreateCommitOnBranchInput from) {
        return new GitHubCreateCommitOnBranchInputBuilder()
                .branch(from.branch())
                .clientMutationId(from.clientMutationId())
                .expectedHeadOid(from.expectedHeadOid())
                .fileChanges(from.fileChanges())
                .message(from.message());
    }

    public GitHubCreateCommitOnBranchInputBuilder branch(final GitHubCommittableBranch branch) {
        this.branch = branch;
        return this;
    }

    public GitHubCreateCommitOnBranchInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateCommitOnBranchInputBuilder expectedHeadOid(final String expectedHeadOid) {
        this.expectedHeadOid = expectedHeadOid;
        return this;
    }

    public GitHubCreateCommitOnBranchInputBuilder fileChanges(final GitHubFileChanges fileChanges) {
        this.fileChanges = fileChanges;
        return this;
    }

    public GitHubCreateCommitOnBranchInputBuilder message(final GitHubCommitMessage message) {
        this.message = message;
        return this;
    }

    public GitHubCreateCommitOnBranchInput build() {
        return new GitHubCreateCommitOnBranchInput(branch, clientMutationId, expectedHeadOid, fileChanges, message);
    }
}
