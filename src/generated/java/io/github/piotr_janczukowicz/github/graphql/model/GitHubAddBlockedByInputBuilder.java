package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddBlockedByInputBuilder {

    private String blockingIssueId;
    private String clientMutationId;
    private String issueId;

    private GitHubAddBlockedByInputBuilder() {}

    public static GitHubAddBlockedByInputBuilder builder() {
        return new GitHubAddBlockedByInputBuilder();
    }

    public static GitHubAddBlockedByInputBuilder builder(final GitHubAddBlockedByInput from) {
        return new GitHubAddBlockedByInputBuilder()
                .blockingIssueId(from.blockingIssueId())
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId());
    }

    public GitHubAddBlockedByInputBuilder blockingIssueId(final String blockingIssueId) {
        this.blockingIssueId = blockingIssueId;
        return this;
    }

    public GitHubAddBlockedByInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddBlockedByInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubAddBlockedByInput build() {
        return new GitHubAddBlockedByInput(blockingIssueId, clientMutationId, issueId);
    }
}
