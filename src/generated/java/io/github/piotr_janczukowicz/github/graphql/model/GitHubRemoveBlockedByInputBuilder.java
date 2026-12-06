package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveBlockedByInputBuilder {

    private String blockingIssueId;
    private String clientMutationId;
    private String issueId;

    private GitHubRemoveBlockedByInputBuilder() {}

    public static GitHubRemoveBlockedByInputBuilder builder() {
        return new GitHubRemoveBlockedByInputBuilder();
    }

    public static GitHubRemoveBlockedByInputBuilder builder(final GitHubRemoveBlockedByInput from) {
        return new GitHubRemoveBlockedByInputBuilder()
                .blockingIssueId(from.blockingIssueId())
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId());
    }

    public GitHubRemoveBlockedByInputBuilder blockingIssueId(final String blockingIssueId) {
        this.blockingIssueId = blockingIssueId;
        return this;
    }

    public GitHubRemoveBlockedByInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveBlockedByInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubRemoveBlockedByInput build() {
        return new GitHubRemoveBlockedByInput(blockingIssueId, clientMutationId, issueId);
    }
}
