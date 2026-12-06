package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPackageFileOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubPackageFileOrderField field;

    private GitHubPackageFileOrderBuilder() {}

    public static GitHubPackageFileOrderBuilder builder() {
        return new GitHubPackageFileOrderBuilder();
    }

    public static GitHubPackageFileOrderBuilder builder(final GitHubPackageFileOrder from) {
        return new GitHubPackageFileOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubPackageFileOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubPackageFileOrderBuilder field(final GitHubPackageFileOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubPackageFileOrder build() {
        return new GitHubPackageFileOrder(direction, field);
    }
}
