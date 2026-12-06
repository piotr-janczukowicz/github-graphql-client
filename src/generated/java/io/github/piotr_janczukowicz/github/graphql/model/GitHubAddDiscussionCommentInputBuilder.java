package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddDiscussionCommentInputBuilder {

    private String body;
    private String clientMutationId;
    private String discussionId;
    private String replyToId;

    private GitHubAddDiscussionCommentInputBuilder() {}

    public static GitHubAddDiscussionCommentInputBuilder builder() {
        return new GitHubAddDiscussionCommentInputBuilder();
    }

    public static GitHubAddDiscussionCommentInputBuilder builder(final GitHubAddDiscussionCommentInput from) {
        return new GitHubAddDiscussionCommentInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .discussionId(from.discussionId())
                .replyToId(from.replyToId());
    }

    public GitHubAddDiscussionCommentInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubAddDiscussionCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddDiscussionCommentInputBuilder discussionId(final String discussionId) {
        this.discussionId = discussionId;
        return this;
    }

    public GitHubAddDiscussionCommentInputBuilder replyToId(final String replyToId) {
        this.replyToId = replyToId;
        return this;
    }

    public GitHubAddDiscussionCommentInput build() {
        return new GitHubAddDiscussionCommentInput(body, clientMutationId, discussionId, replyToId);
    }
}
