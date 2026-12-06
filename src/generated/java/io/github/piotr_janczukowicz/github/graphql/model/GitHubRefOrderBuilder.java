package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRefOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubRefOrderField field;

    private GitHubRefOrderBuilder() {}

    public static GitHubRefOrderBuilder builder() {
        return new GitHubRefOrderBuilder();
    }

    public static GitHubRefOrderBuilder builder(final GitHubRefOrder from) {
        return new GitHubRefOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubRefOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubRefOrderBuilder field(final GitHubRefOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubRefOrder build() {
        return new GitHubRefOrder(direction, field);
    }
}
