package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAbortQueuedMigrationsInputBuilder {

    private String clientMutationId;
    private String ownerId;

    private GitHubAbortQueuedMigrationsInputBuilder() {}

    public static GitHubAbortQueuedMigrationsInputBuilder builder() {
        return new GitHubAbortQueuedMigrationsInputBuilder();
    }

    public static GitHubAbortQueuedMigrationsInputBuilder builder(final GitHubAbortQueuedMigrationsInput from) {
        return new GitHubAbortQueuedMigrationsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ownerId(from.ownerId());
    }

    public GitHubAbortQueuedMigrationsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAbortQueuedMigrationsInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubAbortQueuedMigrationsInput build() {
        return new GitHubAbortQueuedMigrationsInput(clientMutationId, ownerId);
    }
}
