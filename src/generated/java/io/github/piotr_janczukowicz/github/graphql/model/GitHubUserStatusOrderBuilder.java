package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserStatusOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubUserStatusOrderField field;

    private GitHubUserStatusOrderBuilder() {}

    public static GitHubUserStatusOrderBuilder builder() {
        return new GitHubUserStatusOrderBuilder();
    }

    public static GitHubUserStatusOrderBuilder builder(final GitHubUserStatusOrder from) {
        return new GitHubUserStatusOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubUserStatusOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubUserStatusOrderBuilder field(final GitHubUserStatusOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubUserStatusOrder build() {
        return new GitHubUserStatusOrder(direction, field);
    }
}
