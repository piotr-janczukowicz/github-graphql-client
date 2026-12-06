package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPinnedEnvironmentOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubPinnedEnvironmentOrderField field;

    private GitHubPinnedEnvironmentOrderBuilder() {}

    public static GitHubPinnedEnvironmentOrderBuilder builder() {
        return new GitHubPinnedEnvironmentOrderBuilder();
    }

    public static GitHubPinnedEnvironmentOrderBuilder builder(final GitHubPinnedEnvironmentOrder from) {
        return new GitHubPinnedEnvironmentOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubPinnedEnvironmentOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubPinnedEnvironmentOrderBuilder field(final GitHubPinnedEnvironmentOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubPinnedEnvironmentOrder build() {
        return new GitHubPinnedEnvironmentOrder(direction, field);
    }
}
