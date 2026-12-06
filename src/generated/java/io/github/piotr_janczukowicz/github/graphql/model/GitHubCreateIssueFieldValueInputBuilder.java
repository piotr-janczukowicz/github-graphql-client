package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateIssueFieldValueInputBuilder {

    private String clientMutationId;
    private GitHubIssueFieldCreateOrUpdateInput issueField;
    private String issueId;

    private GitHubCreateIssueFieldValueInputBuilder() {}

    public static GitHubCreateIssueFieldValueInputBuilder builder() {
        return new GitHubCreateIssueFieldValueInputBuilder();
    }

    public static GitHubCreateIssueFieldValueInputBuilder builder(final GitHubCreateIssueFieldValueInput from) {
        return new GitHubCreateIssueFieldValueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueField(from.issueField())
                .issueId(from.issueId());
    }

    public GitHubCreateIssueFieldValueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateIssueFieldValueInputBuilder issueField(final GitHubIssueFieldCreateOrUpdateInput issueField) {
        this.issueField = issueField;
        return this;
    }

    public GitHubCreateIssueFieldValueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubCreateIssueFieldValueInput build() {
        return new GitHubCreateIssueFieldValueInput(clientMutationId, issueField, issueId);
    }
}
