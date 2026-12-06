package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryMigrationOrderBuilder {

    private GitHubRepositoryMigrationOrderDirection direction;
    private GitHubRepositoryMigrationOrderField field;

    private GitHubRepositoryMigrationOrderBuilder() {}

    public static GitHubRepositoryMigrationOrderBuilder builder() {
        return new GitHubRepositoryMigrationOrderBuilder();
    }

    public static GitHubRepositoryMigrationOrderBuilder builder(final GitHubRepositoryMigrationOrder from) {
        return new GitHubRepositoryMigrationOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubRepositoryMigrationOrderBuilder direction(final GitHubRepositoryMigrationOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubRepositoryMigrationOrderBuilder field(final GitHubRepositoryMigrationOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubRepositoryMigrationOrder build() {
        return new GitHubRepositoryMigrationOrder(direction, field);
    }
}
