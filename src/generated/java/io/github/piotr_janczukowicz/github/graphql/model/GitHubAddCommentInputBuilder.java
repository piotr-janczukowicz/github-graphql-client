package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddCommentInputBuilder {

    private String body;
    private String clientMutationId;
    private String subjectId;

    private GitHubAddCommentInputBuilder() {}

    public static GitHubAddCommentInputBuilder builder() {
        return new GitHubAddCommentInputBuilder();
    }

    public static GitHubAddCommentInputBuilder builder(final GitHubAddCommentInput from) {
        return new GitHubAddCommentInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .subjectId(from.subjectId());
    }

    public GitHubAddCommentInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubAddCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddCommentInputBuilder subjectId(final String subjectId) {
        this.subjectId = subjectId;
        return this;
    }

    public GitHubAddCommentInput build() {
        return new GitHubAddCommentInput(body, clientMutationId, subjectId);
    }
}
