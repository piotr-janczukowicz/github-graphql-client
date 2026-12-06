package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueDependencyOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubIssueDependencyOrderField field;

    private GitHubIssueDependencyOrderBuilder() {}

    public static GitHubIssueDependencyOrderBuilder builder() {
        return new GitHubIssueDependencyOrderBuilder();
    }

    public static GitHubIssueDependencyOrderBuilder builder(final GitHubIssueDependencyOrder from) {
        return new GitHubIssueDependencyOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubIssueDependencyOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubIssueDependencyOrderBuilder field(final GitHubIssueDependencyOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubIssueDependencyOrder build() {
        return new GitHubIssueDependencyOrder(direction, field);
    }
}
