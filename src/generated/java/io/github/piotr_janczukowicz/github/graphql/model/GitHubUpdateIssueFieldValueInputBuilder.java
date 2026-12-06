package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateIssueFieldValueInputBuilder {

    private String clientMutationId;
    private GitHubIssueFieldCreateOrUpdateInput issueField;
    private String issueId;

    private GitHubUpdateIssueFieldValueInputBuilder() {}

    public static GitHubUpdateIssueFieldValueInputBuilder builder() {
        return new GitHubUpdateIssueFieldValueInputBuilder();
    }

    public static GitHubUpdateIssueFieldValueInputBuilder builder(final GitHubUpdateIssueFieldValueInput from) {
        return new GitHubUpdateIssueFieldValueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueField(from.issueField())
                .issueId(from.issueId());
    }

    public GitHubUpdateIssueFieldValueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateIssueFieldValueInputBuilder issueField(final GitHubIssueFieldCreateOrUpdateInput issueField) {
        this.issueField = issueField;
        return this;
    }

    public GitHubUpdateIssueFieldValueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubUpdateIssueFieldValueInput build() {
        return new GitHubUpdateIssueFieldValueInput(clientMutationId, issueField, issueId);
    }
}
