package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevokeMigratorRoleInputBuilder {

    private String actor;
    private GitHubActorType actorType;
    private String clientMutationId;
    private String organizationId;

    private GitHubRevokeMigratorRoleInputBuilder() {}

    public static GitHubRevokeMigratorRoleInputBuilder builder() {
        return new GitHubRevokeMigratorRoleInputBuilder();
    }

    public static GitHubRevokeMigratorRoleInputBuilder builder(final GitHubRevokeMigratorRoleInput from) {
        return new GitHubRevokeMigratorRoleInputBuilder()
                .actor(from.actor())
                .actorType(from.actorType())
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId());
    }

    public GitHubRevokeMigratorRoleInputBuilder actor(final String actor) {
        this.actor = actor;
        return this;
    }

    public GitHubRevokeMigratorRoleInputBuilder actorType(final GitHubActorType actorType) {
        this.actorType = actorType;
        return this;
    }

    public GitHubRevokeMigratorRoleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRevokeMigratorRoleInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubRevokeMigratorRoleInput build() {
        return new GitHubRevokeMigratorRoleInput(actor, actorType, clientMutationId, organizationId);
    }
}
