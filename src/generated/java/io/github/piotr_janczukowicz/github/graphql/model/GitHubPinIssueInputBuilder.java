package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPinIssueInputBuilder {

    private String clientMutationId;
    private String issueId;

    private GitHubPinIssueInputBuilder() {}

    public static GitHubPinIssueInputBuilder builder() {
        return new GitHubPinIssueInputBuilder();
    }

    public static GitHubPinIssueInputBuilder builder(final GitHubPinIssueInput from) {
        return new GitHubPinIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId());
    }

    public GitHubPinIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubPinIssueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubPinIssueInput build() {
        return new GitHubPinIssueInput(clientMutationId, issueId);
    }
}
