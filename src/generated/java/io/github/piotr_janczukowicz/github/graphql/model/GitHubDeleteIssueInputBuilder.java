package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteIssueInputBuilder {

    private String clientMutationId;
    private String issueId;

    private GitHubDeleteIssueInputBuilder() {}

    public static GitHubDeleteIssueInputBuilder builder() {
        return new GitHubDeleteIssueInputBuilder();
    }

    public static GitHubDeleteIssueInputBuilder builder(final GitHubDeleteIssueInput from) {
        return new GitHubDeleteIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId());
    }

    public GitHubDeleteIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteIssueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubDeleteIssueInput build() {
        return new GitHubDeleteIssueInput(clientMutationId, issueId);
    }
}
