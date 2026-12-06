package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnmarkDiscussionCommentAsAnswerInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubUnmarkDiscussionCommentAsAnswerInputBuilder() {}

    public static GitHubUnmarkDiscussionCommentAsAnswerInputBuilder builder() {
        return new GitHubUnmarkDiscussionCommentAsAnswerInputBuilder();
    }

    public static GitHubUnmarkDiscussionCommentAsAnswerInputBuilder builder(final GitHubUnmarkDiscussionCommentAsAnswerInput from) {
        return new GitHubUnmarkDiscussionCommentAsAnswerInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubUnmarkDiscussionCommentAsAnswerInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnmarkDiscussionCommentAsAnswerInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubUnmarkDiscussionCommentAsAnswerInput build() {
        return new GitHubUnmarkDiscussionCommentAsAnswerInput(clientMutationId, id);
    }
}
