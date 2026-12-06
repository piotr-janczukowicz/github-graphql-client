package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReopenIssueInputBuilder {

    private String clientMutationId;
    private String issueId;

    private GitHubReopenIssueInputBuilder() {}

    public static GitHubReopenIssueInputBuilder builder() {
        return new GitHubReopenIssueInputBuilder();
    }

    public static GitHubReopenIssueInputBuilder builder(final GitHubReopenIssueInput from) {
        return new GitHubReopenIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId());
    }

    public GitHubReopenIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubReopenIssueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubReopenIssueInput build() {
        return new GitHubReopenIssueInput(clientMutationId, issueId);
    }
}
