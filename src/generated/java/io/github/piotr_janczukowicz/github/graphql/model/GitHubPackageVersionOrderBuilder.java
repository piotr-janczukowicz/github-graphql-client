package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPackageVersionOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubPackageVersionOrderField field;

    private GitHubPackageVersionOrderBuilder() {}

    public static GitHubPackageVersionOrderBuilder builder() {
        return new GitHubPackageVersionOrderBuilder();
    }

    public static GitHubPackageVersionOrderBuilder builder(final GitHubPackageVersionOrder from) {
        return new GitHubPackageVersionOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubPackageVersionOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubPackageVersionOrderBuilder field(final GitHubPackageVersionOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubPackageVersionOrder build() {
        return new GitHubPackageVersionOrder(direction, field);
    }
}
