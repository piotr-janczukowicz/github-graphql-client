package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveUpvoteInputBuilder {

    private String clientMutationId;
    private String subjectId;

    private GitHubRemoveUpvoteInputBuilder() {}

    public static GitHubRemoveUpvoteInputBuilder builder() {
        return new GitHubRemoveUpvoteInputBuilder();
    }

    public static GitHubRemoveUpvoteInputBuilder builder(final GitHubRemoveUpvoteInput from) {
        return new GitHubRemoveUpvoteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .subjectId(from.subjectId());
    }

    public GitHubRemoveUpvoteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveUpvoteInputBuilder subjectId(final String subjectId) {
        this.subjectId = subjectId;
        return this;
    }

    public GitHubRemoveUpvoteInput build() {
        return new GitHubRemoveUpvoteInput(clientMutationId, subjectId);
    }
}
