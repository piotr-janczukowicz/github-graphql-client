package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetIssueStatusInputBuilder {

    private String clientMutationId;
    private String duplicateIssueId;
    private String issueId;
    private String statusId;

    private GitHubSetIssueStatusInputBuilder() {}

    public static GitHubSetIssueStatusInputBuilder builder() {
        return new GitHubSetIssueStatusInputBuilder();
    }

    public static GitHubSetIssueStatusInputBuilder builder(final GitHubSetIssueStatusInput from) {
        return new GitHubSetIssueStatusInputBuilder()
                .clientMutationId(from.clientMutationId())
                .duplicateIssueId(from.duplicateIssueId())
                .issueId(from.issueId())
                .statusId(from.statusId());
    }

    public GitHubSetIssueStatusInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubSetIssueStatusInputBuilder duplicateIssueId(final String duplicateIssueId) {
        this.duplicateIssueId = duplicateIssueId;
        return this;
    }

    public GitHubSetIssueStatusInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubSetIssueStatusInputBuilder statusId(final String statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitHubSetIssueStatusInput build() {
        return new GitHubSetIssueStatusInput(clientMutationId, duplicateIssueId, issueId, statusId);
    }
}
