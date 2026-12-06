package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAbortRepositoryMigrationInputBuilder {

    private String clientMutationId;
    private String migrationId;

    private GitHubAbortRepositoryMigrationInputBuilder() {}

    public static GitHubAbortRepositoryMigrationInputBuilder builder() {
        return new GitHubAbortRepositoryMigrationInputBuilder();
    }

    public static GitHubAbortRepositoryMigrationInputBuilder builder(final GitHubAbortRepositoryMigrationInput from) {
        return new GitHubAbortRepositoryMigrationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .migrationId(from.migrationId());
    }

    public GitHubAbortRepositoryMigrationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAbortRepositoryMigrationInputBuilder migrationId(final String migrationId) {
        this.migrationId = migrationId;
        return this;
    }

    public GitHubAbortRepositoryMigrationInput build() {
        return new GitHubAbortRepositoryMigrationInput(clientMutationId, migrationId);
    }
}
