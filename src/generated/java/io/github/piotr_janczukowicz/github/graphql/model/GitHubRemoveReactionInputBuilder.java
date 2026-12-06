package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveReactionInputBuilder {

    private String clientMutationId;
    private GitHubReactionContent content;
    private String subjectId;

    private GitHubRemoveReactionInputBuilder() {}

    public static GitHubRemoveReactionInputBuilder builder() {
        return new GitHubRemoveReactionInputBuilder();
    }

    public static GitHubRemoveReactionInputBuilder builder(final GitHubRemoveReactionInput from) {
        return new GitHubRemoveReactionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .content(from.content())
                .subjectId(from.subjectId());
    }

    public GitHubRemoveReactionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveReactionInputBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubRemoveReactionInputBuilder subjectId(final String subjectId) {
        this.subjectId = subjectId;
        return this;
    }

    public GitHubRemoveReactionInput build() {
        return new GitHubRemoveReactionInput(clientMutationId, content, subjectId);
    }
}
