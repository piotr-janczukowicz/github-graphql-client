package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnminimizeCommentInputBuilder {

    private String clientMutationId;
    private String subjectId;

    private GitHubUnminimizeCommentInputBuilder() {}

    public static GitHubUnminimizeCommentInputBuilder builder() {
        return new GitHubUnminimizeCommentInputBuilder();
    }

    public static GitHubUnminimizeCommentInputBuilder builder(final GitHubUnminimizeCommentInput from) {
        return new GitHubUnminimizeCommentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .subjectId(from.subjectId());
    }

    public GitHubUnminimizeCommentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnminimizeCommentInputBuilder subjectId(final String subjectId) {
        this.subjectId = subjectId;
        return this;
    }

    public GitHubUnminimizeCommentInput build() {
        return new GitHubUnminimizeCommentInput(clientMutationId, subjectId);
    }
}
