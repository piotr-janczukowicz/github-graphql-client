package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateLinkedBranchInputBuilder {

    private String clientMutationId;
    private String issueId;
    private String name;
    private String oid;
    private String repositoryId;

    private GitHubCreateLinkedBranchInputBuilder() {}

    public static GitHubCreateLinkedBranchInputBuilder builder() {
        return new GitHubCreateLinkedBranchInputBuilder();
    }

    public static GitHubCreateLinkedBranchInputBuilder builder(final GitHubCreateLinkedBranchInput from) {
        return new GitHubCreateLinkedBranchInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId())
                .name(from.name())
                .oid(from.oid())
                .repositoryId(from.repositoryId());
    }

    public GitHubCreateLinkedBranchInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateLinkedBranchInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubCreateLinkedBranchInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateLinkedBranchInputBuilder oid(final String oid) {
        this.oid = oid;
        return this;
    }

    public GitHubCreateLinkedBranchInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateLinkedBranchInput build() {
        return new GitHubCreateLinkedBranchInput(clientMutationId, issueId, name, oid, repositoryId);
    }
}
