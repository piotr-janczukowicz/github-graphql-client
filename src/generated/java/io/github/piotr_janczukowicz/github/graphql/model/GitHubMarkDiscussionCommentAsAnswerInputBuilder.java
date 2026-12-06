package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMarkDiscussionCommentAsAnswerInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubMarkDiscussionCommentAsAnswerInputBuilder() {}

    public static GitHubMarkDiscussionCommentAsAnswerInputBuilder builder() {
        return new GitHubMarkDiscussionCommentAsAnswerInputBuilder();
    }

    public static GitHubMarkDiscussionCommentAsAnswerInputBuilder builder(final GitHubMarkDiscussionCommentAsAnswerInput from) {
        return new GitHubMarkDiscussionCommentAsAnswerInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubMarkDiscussionCommentAsAnswerInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubMarkDiscussionCommentAsAnswerInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubMarkDiscussionCommentAsAnswerInput build() {
        return new GitHubMarkDiscussionCommentAsAnswerInput(clientMutationId, id);
    }
}
