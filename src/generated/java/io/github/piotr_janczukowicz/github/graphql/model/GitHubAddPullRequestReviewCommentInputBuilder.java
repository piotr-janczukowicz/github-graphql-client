package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddPullRequestReviewCommentInputBuilder {

    private String body;
    private String clientMutationId;
    private String commitOID;
    private String inReplyTo;
    private String path;
    private Integer position;
    private String pullRequestId;
    private String pullRequestReviewId;

    private GitHubAddPullRequestReviewCommentInputBuilder() {}

    public static GitHubAddPullRequestReviewCommentInputBuilder builder() {
        return new GitHubAddPullRequestReviewCommentInputBuilder();
    }

    public static GitHubAddPullRequestReviewCommentInputBuilder builder(final GitHubAddPullRequestReviewCommentInput from) {
        return new GitHubAddPullRequestReviewCommentInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .commitOID(from.commitOID())
                .inReplyTo(from.inReplyTo())
                .path(from.path())
                .position(from.position())
                .pullRequestId(from.pullRequestId())
                .pullRequestReviewId(from.pullRequestReviewId());
    }

    public GitHubAddPullRequestReviewCommentInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubAddPullRequestReviewCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddPullRequestReviewCommentInputBuilder commitOID(final String commitOID) {
        this.commitOID = commitOID;
        return this;
    }

    public GitHubAddPullRequestReviewCommentInputBuilder inReplyTo(final String inReplyTo) {
        this.inReplyTo = inReplyTo;
        return this;
    }

    public GitHubAddPullRequestReviewCommentInputBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubAddPullRequestReviewCommentInputBuilder position(final Integer position) {
        this.position = position;
        return this;
    }

    public GitHubAddPullRequestReviewCommentInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubAddPullRequestReviewCommentInputBuilder pullRequestReviewId(final String pullRequestReviewId) {
        this.pullRequestReviewId = pullRequestReviewId;
        return this;
    }

    public GitHubAddPullRequestReviewCommentInput build() {
        return new GitHubAddPullRequestReviewCommentInput(body, clientMutationId, commitOID, inReplyTo, path, position, pullRequestId, pullRequestReviewId);
    }
}
