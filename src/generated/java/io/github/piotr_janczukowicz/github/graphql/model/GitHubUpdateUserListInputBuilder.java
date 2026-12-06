package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateUserListInputBuilder {

    private String clientMutationId;
    private String description;
    private Boolean isPrivate;
    private String listId;
    private String name;

    private GitHubUpdateUserListInputBuilder() {}

    public static GitHubUpdateUserListInputBuilder builder() {
        return new GitHubUpdateUserListInputBuilder();
    }

    public static GitHubUpdateUserListInputBuilder builder(final GitHubUpdateUserListInput from) {
        return new GitHubUpdateUserListInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .isPrivate(from.isPrivate())
                .listId(from.listId())
                .name(from.name());
    }

    public GitHubUpdateUserListInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateUserListInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateUserListInputBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubUpdateUserListInputBuilder listId(final String listId) {
        this.listId = listId;
        return this;
    }

    public GitHubUpdateUserListInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateUserListInput build() {
        return new GitHubUpdateUserListInput(clientMutationId, description, isPrivate, listId, name);
    }
}
