package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTransferIssueInputBuilder {

    private String clientMutationId;
    private Boolean createLabelsIfMissing;
    private String issueId;
    private String repositoryId;

    private GitHubTransferIssueInputBuilder() {}

    public static GitHubTransferIssueInputBuilder builder() {
        return new GitHubTransferIssueInputBuilder();
    }

    public static GitHubTransferIssueInputBuilder builder(final GitHubTransferIssueInput from) {
        return new GitHubTransferIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .createLabelsIfMissing(from.createLabelsIfMissing())
                .issueId(from.issueId())
                .repositoryId(from.repositoryId());
    }

    public GitHubTransferIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubTransferIssueInputBuilder createLabelsIfMissing(final Boolean createLabelsIfMissing) {
        this.createLabelsIfMissing = createLabelsIfMissing;
        return this;
    }

    public GitHubTransferIssueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubTransferIssueInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubTransferIssueInput build() {
        return new GitHubTransferIssueInput(clientMutationId, createLabelsIfMissing, issueId, repositoryId);
    }
}
