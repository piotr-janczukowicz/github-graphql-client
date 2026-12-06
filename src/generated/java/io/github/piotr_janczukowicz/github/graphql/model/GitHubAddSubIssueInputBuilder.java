package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddSubIssueInputBuilder {

    private String clientMutationId;
    private String issueId;
    private Boolean replaceParent;
    private String subIssueId;
    private String subIssueUrl;

    private GitHubAddSubIssueInputBuilder() {}

    public static GitHubAddSubIssueInputBuilder builder() {
        return new GitHubAddSubIssueInputBuilder();
    }

    public static GitHubAddSubIssueInputBuilder builder(final GitHubAddSubIssueInput from) {
        return new GitHubAddSubIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId())
                .replaceParent(from.replaceParent())
                .subIssueId(from.subIssueId())
                .subIssueUrl(from.subIssueUrl());
    }

    public GitHubAddSubIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddSubIssueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubAddSubIssueInputBuilder replaceParent(final Boolean replaceParent) {
        this.replaceParent = replaceParent;
        return this;
    }

    public GitHubAddSubIssueInputBuilder subIssueId(final String subIssueId) {
        this.subIssueId = subIssueId;
        return this;
    }

    public GitHubAddSubIssueInputBuilder subIssueUrl(final String subIssueUrl) {
        this.subIssueUrl = subIssueUrl;
        return this;
    }

    public GitHubAddSubIssueInput build() {
        return new GitHubAddSubIssueInput(clientMutationId, issueId, replaceParent, subIssueId, subIssueUrl);
    }
}
