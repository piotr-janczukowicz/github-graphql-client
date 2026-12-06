package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2OrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubProjectV2OrderField field;

    private GitHubProjectV2OrderBuilder() {}

    public static GitHubProjectV2OrderBuilder builder() {
        return new GitHubProjectV2OrderBuilder();
    }

    public static GitHubProjectV2OrderBuilder builder(final GitHubProjectV2Order from) {
        return new GitHubProjectV2OrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubProjectV2OrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubProjectV2OrderBuilder field(final GitHubProjectV2OrderField field) {
        this.field = field;
        return this;
    }

    public GitHubProjectV2Order build() {
        return new GitHubProjectV2Order(direction, field);
    }
}
