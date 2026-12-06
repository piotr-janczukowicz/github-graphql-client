package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGrantMigratorRoleInputBuilder {

    private String actor;
    private GitHubActorType actorType;
    private String clientMutationId;
    private String organizationId;

    private GitHubGrantMigratorRoleInputBuilder() {}

    public static GitHubGrantMigratorRoleInputBuilder builder() {
        return new GitHubGrantMigratorRoleInputBuilder();
    }

    public static GitHubGrantMigratorRoleInputBuilder builder(final GitHubGrantMigratorRoleInput from) {
        return new GitHubGrantMigratorRoleInputBuilder()
                .actor(from.actor())
                .actorType(from.actorType())
                .clientMutationId(from.clientMutationId())
                .organizationId(from.organizationId());
    }

    public GitHubGrantMigratorRoleInputBuilder actor(final String actor) {
        this.actor = actor;
        return this;
    }

    public GitHubGrantMigratorRoleInputBuilder actorType(final GitHubActorType actorType) {
        this.actorType = actorType;
        return this;
    }

    public GitHubGrantMigratorRoleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubGrantMigratorRoleInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubGrantMigratorRoleInput build() {
        return new GitHubGrantMigratorRoleInput(actor, actorType, clientMutationId, organizationId);
    }
}
