package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubProjectOrderField field;

    private GitHubProjectOrderBuilder() {}

    public static GitHubProjectOrderBuilder builder() {
        return new GitHubProjectOrderBuilder();
    }

    public static GitHubProjectOrderBuilder builder(final GitHubProjectOrder from) {
        return new GitHubProjectOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubProjectOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubProjectOrderBuilder field(final GitHubProjectOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubProjectOrder build() {
        return new GitHubProjectOrder(direction, field);
    }
}
