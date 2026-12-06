package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveSubIssueInputBuilder {

    private String clientMutationId;
    private String issueId;
    private String subIssueId;

    private GitHubRemoveSubIssueInputBuilder() {}

    public static GitHubRemoveSubIssueInputBuilder builder() {
        return new GitHubRemoveSubIssueInputBuilder();
    }

    public static GitHubRemoveSubIssueInputBuilder builder(final GitHubRemoveSubIssueInput from) {
        return new GitHubRemoveSubIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId())
                .subIssueId(from.subIssueId());
    }

    public GitHubRemoveSubIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveSubIssueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubRemoveSubIssueInputBuilder subIssueId(final String subIssueId) {
        this.subIssueId = subIssueId;
        return this;
    }

    public GitHubRemoveSubIssueInput build() {
        return new GitHubRemoveSubIssueInput(clientMutationId, issueId, subIssueId);
    }
}
