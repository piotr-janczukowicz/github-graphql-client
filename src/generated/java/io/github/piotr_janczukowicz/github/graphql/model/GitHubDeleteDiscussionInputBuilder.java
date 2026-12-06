package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteDiscussionInputBuilder {

    private String clientMutationId;
    private String id;

    private GitHubDeleteDiscussionInputBuilder() {}

    public static GitHubDeleteDiscussionInputBuilder builder() {
        return new GitHubDeleteDiscussionInputBuilder();
    }

    public static GitHubDeleteDiscussionInputBuilder builder(final GitHubDeleteDiscussionInput from) {
        return new GitHubDeleteDiscussionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id());
    }

    public GitHubDeleteDiscussionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteDiscussionInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubDeleteDiscussionInput build() {
        return new GitHubDeleteDiscussionInput(clientMutationId, id);
    }
}
