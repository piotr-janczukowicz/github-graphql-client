package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateDiscussionCommentInputBuilder {

    private String body;
    private String clientMutationId;
    private String commentId;

    private GitHubUpdateDiscussionCommentInputBuilder() {}

    public static GitHubUpdateDiscussionCommentInputBuilder builder() {
        return new GitHubUpdateDiscussionCommentInputBuilder();
    }

    public static GitHubUpdateDiscussionCommentInputBuilder builder(final GitHubUpdateDiscussionCommentInput from) {
        return new GitHubUpdateDiscussionCommentInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .commentId(from.commentId());
    }

    public GitHubUpdateDiscussionCommentInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateDiscussionCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateDiscussionCommentInputBuilder commentId(final String commentId) {
        this.commentId = commentId;
        return this;
    }

    public GitHubUpdateDiscussionCommentInput build() {
        return new GitHubUpdateDiscussionCommentInput(body, clientMutationId, commentId);
    }
}
