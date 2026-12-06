package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReprioritizeSubIssueInputBuilder {

    private String afterId;
    private String beforeId;
    private String clientMutationId;
    private String issueId;
    private String subIssueId;

    private GitHubReprioritizeSubIssueInputBuilder() {}

    public static GitHubReprioritizeSubIssueInputBuilder builder() {
        return new GitHubReprioritizeSubIssueInputBuilder();
    }

    public static GitHubReprioritizeSubIssueInputBuilder builder(final GitHubReprioritizeSubIssueInput from) {
        return new GitHubReprioritizeSubIssueInputBuilder()
                .afterId(from.afterId())
                .beforeId(from.beforeId())
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId())
                .subIssueId(from.subIssueId());
    }

    public GitHubReprioritizeSubIssueInputBuilder afterId(final String afterId) {
        this.afterId = afterId;
        return this;
    }

    public GitHubReprioritizeSubIssueInputBuilder beforeId(final String beforeId) {
        this.beforeId = beforeId;
        return this;
    }

    public GitHubReprioritizeSubIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubReprioritizeSubIssueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubReprioritizeSubIssueInputBuilder subIssueId(final String subIssueId) {
        this.subIssueId = subIssueId;
        return this;
    }

    public GitHubReprioritizeSubIssueInput build() {
        return new GitHubReprioritizeSubIssueInput(afterId, beforeId, clientMutationId, issueId, subIssueId);
    }
}
