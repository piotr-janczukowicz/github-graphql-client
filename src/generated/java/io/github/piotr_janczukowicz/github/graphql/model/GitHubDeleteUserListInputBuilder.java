package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteUserListInputBuilder {

    private String clientMutationId;
    private String listId;

    private GitHubDeleteUserListInputBuilder() {}

    public static GitHubDeleteUserListInputBuilder builder() {
        return new GitHubDeleteUserListInputBuilder();
    }

    public static GitHubDeleteUserListInputBuilder builder(final GitHubDeleteUserListInput from) {
        return new GitHubDeleteUserListInputBuilder()
                .clientMutationId(from.clientMutationId())
                .listId(from.listId());
    }

    public GitHubDeleteUserListInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteUserListInputBuilder listId(final String listId) {
        this.listId = listId;
        return this;
    }

    public GitHubDeleteUserListInput build() {
        return new GitHubDeleteUserListInput(clientMutationId, listId);
    }
}
