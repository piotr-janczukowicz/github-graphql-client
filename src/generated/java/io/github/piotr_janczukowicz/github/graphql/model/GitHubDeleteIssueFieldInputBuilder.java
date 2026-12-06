package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteIssueFieldInputBuilder {

    private String clientMutationId;
    private String fieldId;

    private GitHubDeleteIssueFieldInputBuilder() {}

    public static GitHubDeleteIssueFieldInputBuilder builder() {
        return new GitHubDeleteIssueFieldInputBuilder();
    }

    public static GitHubDeleteIssueFieldInputBuilder builder(final GitHubDeleteIssueFieldInput from) {
        return new GitHubDeleteIssueFieldInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fieldId(from.fieldId());
    }

    public GitHubDeleteIssueFieldInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteIssueFieldInputBuilder fieldId(final String fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubDeleteIssueFieldInput build() {
        return new GitHubDeleteIssueFieldInput(clientMutationId, fieldId);
    }
}
