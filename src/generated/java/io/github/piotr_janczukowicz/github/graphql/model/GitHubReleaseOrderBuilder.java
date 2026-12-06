package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReleaseOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubReleaseOrderField field;

    private GitHubReleaseOrderBuilder() {}

    public static GitHubReleaseOrderBuilder builder() {
        return new GitHubReleaseOrderBuilder();
    }

    public static GitHubReleaseOrderBuilder builder(final GitHubReleaseOrder from) {
        return new GitHubReleaseOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubReleaseOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubReleaseOrderBuilder field(final GitHubReleaseOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubReleaseOrder build() {
        return new GitHubReleaseOrder(direction, field);
    }
}
