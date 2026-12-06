package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateIssueIssueTypeInputBuilder {

    private String clientMutationId;
    private String issueId;
    private String issueTypeId;

    private GitHubUpdateIssueIssueTypeInputBuilder() {}

    public static GitHubUpdateIssueIssueTypeInputBuilder builder() {
        return new GitHubUpdateIssueIssueTypeInputBuilder();
    }

    public static GitHubUpdateIssueIssueTypeInputBuilder builder(final GitHubUpdateIssueIssueTypeInput from) {
        return new GitHubUpdateIssueIssueTypeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId())
                .issueTypeId(from.issueTypeId());
    }

    public GitHubUpdateIssueIssueTypeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateIssueIssueTypeInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubUpdateIssueIssueTypeInputBuilder issueTypeId(final String issueTypeId) {
        this.issueTypeId = issueTypeId;
        return this;
    }

    public GitHubUpdateIssueIssueTypeInput build() {
        return new GitHubUpdateIssueIssueTypeInput(clientMutationId, issueId, issueTypeId);
    }
}
