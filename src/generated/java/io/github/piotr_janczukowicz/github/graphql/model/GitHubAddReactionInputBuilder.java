package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddReactionInputBuilder {

    private String clientMutationId;
    private GitHubReactionContent content;
    private String subjectId;

    private GitHubAddReactionInputBuilder() {}

    public static GitHubAddReactionInputBuilder builder() {
        return new GitHubAddReactionInputBuilder();
    }

    public static GitHubAddReactionInputBuilder builder(final GitHubAddReactionInput from) {
        return new GitHubAddReactionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .content(from.content())
                .subjectId(from.subjectId());
    }

    public GitHubAddReactionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddReactionInputBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubAddReactionInputBuilder subjectId(final String subjectId) {
        this.subjectId = subjectId;
        return this;
    }

    public GitHubAddReactionInput build() {
        return new GitHubAddReactionInput(clientMutationId, content, subjectId);
    }
}
