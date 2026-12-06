package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateRefInputBuilder {

    private String clientMutationId;
    private String name;
    private String oid;
    private String repositoryId;

    private GitHubCreateRefInputBuilder() {}

    public static GitHubCreateRefInputBuilder builder() {
        return new GitHubCreateRefInputBuilder();
    }

    public static GitHubCreateRefInputBuilder builder(final GitHubCreateRefInput from) {
        return new GitHubCreateRefInputBuilder()
                .clientMutationId(from.clientMutationId())
                .name(from.name())
                .oid(from.oid())
                .repositoryId(from.repositoryId());
    }

    public GitHubCreateRefInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateRefInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateRefInputBuilder oid(final String oid) {
        this.oid = oid;
        return this;
    }

    public GitHubCreateRefInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateRefInput build() {
        return new GitHubCreateRefInput(clientMutationId, name, oid, repositoryId);
    }
}
