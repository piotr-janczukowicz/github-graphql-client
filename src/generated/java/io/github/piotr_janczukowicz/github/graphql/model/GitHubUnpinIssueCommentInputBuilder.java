package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnpinIssueCommentInputBuilder {

    private String clientMutationId;
    private String issueCommentId;

    private GitHubUnpinIssueCommentInputBuilder() {}

    public static GitHubUnpinIssueCommentInputBuilder builder() {
        return new GitHubUnpinIssueCommentInputBuilder();
    }

    public static GitHubUnpinIssueCommentInputBuilder builder(final GitHubUnpinIssueCommentInput from) {
        return new GitHubUnpinIssueCommentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueCommentId(from.issueCommentId());
    }

    public GitHubUnpinIssueCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnpinIssueCommentInputBuilder issueCommentId(final String issueCommentId) {
        this.issueCommentId = issueCommentId;
        return this;
    }

    public GitHubUnpinIssueCommentInput build() {
        return new GitHubUnpinIssueCommentInput(clientMutationId, issueCommentId);
    }
}
