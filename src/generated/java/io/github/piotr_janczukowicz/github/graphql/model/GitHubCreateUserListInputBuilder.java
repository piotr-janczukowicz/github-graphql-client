package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateUserListInputBuilder {

    private String clientMutationId;
    private String description;
    private Boolean isPrivate;
    private String name;

    private GitHubCreateUserListInputBuilder() {}

    public static GitHubCreateUserListInputBuilder builder() {
        return new GitHubCreateUserListInputBuilder();
    }

    public static GitHubCreateUserListInputBuilder builder(final GitHubCreateUserListInput from) {
        return new GitHubCreateUserListInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .isPrivate(from.isPrivate())
                .name(from.name());
    }

    public GitHubCreateUserListInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateUserListInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateUserListInputBuilder isPrivate(final Boolean isPrivate) {
        this.isPrivate = isPrivate;
        return this;
    }

    public GitHubCreateUserListInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateUserListInput build() {
        return new GitHubCreateUserListInput(clientMutationId, description, isPrivate, name);
    }
}
