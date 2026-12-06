package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubRepositoryOrderField field;

    private GitHubRepositoryOrderBuilder() {}

    public static GitHubRepositoryOrderBuilder builder() {
        return new GitHubRepositoryOrderBuilder();
    }

    public static GitHubRepositoryOrderBuilder builder(final GitHubRepositoryOrder from) {
        return new GitHubRepositoryOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubRepositoryOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubRepositoryOrderBuilder field(final GitHubRepositoryOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubRepositoryOrder build() {
        return new GitHubRepositoryOrder(direction, field);
    }
}
