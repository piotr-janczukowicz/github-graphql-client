package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPackageOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubPackageOrderField field;

    private GitHubPackageOrderBuilder() {}

    public static GitHubPackageOrderBuilder builder() {
        return new GitHubPackageOrderBuilder();
    }

    public static GitHubPackageOrderBuilder builder(final GitHubPackageOrder from) {
        return new GitHubPackageOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubPackageOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubPackageOrderBuilder field(final GitHubPackageOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubPackageOrder build() {
        return new GitHubPackageOrder(direction, field);
    }
}
