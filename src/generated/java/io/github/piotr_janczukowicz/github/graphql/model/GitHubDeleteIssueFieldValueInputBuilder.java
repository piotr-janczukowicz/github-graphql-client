package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteIssueFieldValueInputBuilder {

    private String clientMutationId;
    private String fieldId;
    private String issueId;

    private GitHubDeleteIssueFieldValueInputBuilder() {}

    public static GitHubDeleteIssueFieldValueInputBuilder builder() {
        return new GitHubDeleteIssueFieldValueInputBuilder();
    }

    public static GitHubDeleteIssueFieldValueInputBuilder builder(final GitHubDeleteIssueFieldValueInput from) {
        return new GitHubDeleteIssueFieldValueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fieldId(from.fieldId())
                .issueId(from.issueId());
    }

    public GitHubDeleteIssueFieldValueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteIssueFieldValueInputBuilder fieldId(final String fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubDeleteIssueFieldValueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubDeleteIssueFieldValueInput build() {
        return new GitHubDeleteIssueFieldValueInput(clientMutationId, fieldId, issueId);
    }
}
