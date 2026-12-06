package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMergeBranchInputBuilder {

    private String authorEmail;
    private String base;
    private String clientMutationId;
    private String commitMessage;
    private String head;
    private String repositoryId;

    private GitHubMergeBranchInputBuilder() {}

    public static GitHubMergeBranchInputBuilder builder() {
        return new GitHubMergeBranchInputBuilder();
    }

    public static GitHubMergeBranchInputBuilder builder(final GitHubMergeBranchInput from) {
        return new GitHubMergeBranchInputBuilder()
                .authorEmail(from.authorEmail())
                .base(from.base())
                .clientMutationId(from.clientMutationId())
                .commitMessage(from.commitMessage())
                .head(from.head())
                .repositoryId(from.repositoryId());
    }

    public GitHubMergeBranchInputBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitHubMergeBranchInputBuilder base(final String base) {
        this.base = base;
        return this;
    }

    public GitHubMergeBranchInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubMergeBranchInputBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitHubMergeBranchInputBuilder head(final String head) {
        this.head = head;
        return this;
    }

    public GitHubMergeBranchInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubMergeBranchInput build() {
        return new GitHubMergeBranchInput(authorEmail, base, clientMutationId, commitMessage, head, repositoryId);
    }
}
