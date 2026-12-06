package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteIssueTypeInputBuilder {

    private String clientMutationId;
    private String issueTypeId;

    private GitHubDeleteIssueTypeInputBuilder() {}

    public static GitHubDeleteIssueTypeInputBuilder builder() {
        return new GitHubDeleteIssueTypeInputBuilder();
    }

    public static GitHubDeleteIssueTypeInputBuilder builder(final GitHubDeleteIssueTypeInput from) {
        return new GitHubDeleteIssueTypeInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueTypeId(from.issueTypeId());
    }

    public GitHubDeleteIssueTypeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteIssueTypeInputBuilder issueTypeId(final String issueTypeId) {
        this.issueTypeId = issueTypeId;
        return this;
    }

    public GitHubDeleteIssueTypeInput build() {
        return new GitHubDeleteIssueTypeInput(clientMutationId, issueTypeId);
    }
}
