package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteDiscussionCommentInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubDeleteDiscussionCommentInputBuilder() {}

    public static GitHubDeleteDiscussionCommentInputBuilder builder() {
        return new GitHubDeleteDiscussionCommentInputBuilder();
    }

    public static GitHubDeleteDiscussionCommentInputBuilder builder(final GitHubDeleteDiscussionCommentInput from) {
        return new GitHubDeleteDiscussionCommentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubDeleteDiscussionCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteDiscussionCommentInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubDeleteDiscussionCommentInput build() {
        return new GitHubDeleteDiscussionCommentInput(clientMutationId, id);
    }
}
