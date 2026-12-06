package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddUpvoteInputBuilder {

    private String clientMutationId;
    private String subjectId;

    private GitHubAddUpvoteInputBuilder() {}

    public static GitHubAddUpvoteInputBuilder builder() {
        return new GitHubAddUpvoteInputBuilder();
    }

    public static GitHubAddUpvoteInputBuilder builder(final GitHubAddUpvoteInput from) {
        return new GitHubAddUpvoteInputBuilder()
                .clientMutationId(from.clientMutationId())
                .subjectId(from.subjectId());
    }

    public GitHubAddUpvoteInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddUpvoteInputBuilder subjectId(final String subjectId) {
        this.subjectId = subjectId;
        return this;
    }

    public GitHubAddUpvoteInput build() {
        return new GitHubAddUpvoteInput(clientMutationId, subjectId);
    }
}
