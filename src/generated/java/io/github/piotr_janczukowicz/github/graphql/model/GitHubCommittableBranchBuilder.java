package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCommittableBranchBuilder {

    private String branchName;
    private String id;
    private String repositoryNameWithOwner;

    private GitHubCommittableBranchBuilder() {}

    public static GitHubCommittableBranchBuilder builder() {
        return new GitHubCommittableBranchBuilder();
    }

    public static GitHubCommittableBranchBuilder builder(final GitHubCommittableBranch from) {
        return new GitHubCommittableBranchBuilder()
                .branchName(from.branchName())
                .id(from.id())
                .repositoryNameWithOwner(from.repositoryNameWithOwner());
    }

    public GitHubCommittableBranchBuilder branchName(final String branchName) {
        this.branchName = branchName;
        return this;
    }

    public GitHubCommittableBranchBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCommittableBranchBuilder repositoryNameWithOwner(final String repositoryNameWithOwner) {
        this.repositoryNameWithOwner = repositoryNameWithOwner;
        return this;
    }

    public GitHubCommittableBranch build() {
        return new GitHubCommittableBranch(branchName, id, repositoryNameWithOwner);
    }
}
