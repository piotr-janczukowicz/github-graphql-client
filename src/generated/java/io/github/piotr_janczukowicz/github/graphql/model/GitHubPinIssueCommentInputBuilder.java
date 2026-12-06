package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPinIssueCommentInputBuilder {

    private String clientMutationId;
    private String issueCommentId;

    private GitHubPinIssueCommentInputBuilder() {}

    public static GitHubPinIssueCommentInputBuilder builder() {
        return new GitHubPinIssueCommentInputBuilder();
    }

    public static GitHubPinIssueCommentInputBuilder builder(final GitHubPinIssueCommentInput from) {
        return new GitHubPinIssueCommentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueCommentId(from.issueCommentId());
    }

    public GitHubPinIssueCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubPinIssueCommentInputBuilder issueCommentId(final String issueCommentId) {
        this.issueCommentId = issueCommentId;
        return this;
    }

    public GitHubPinIssueCommentInput build() {
        return new GitHubPinIssueCommentInput(clientMutationId, issueCommentId);
    }
}
