package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnvironmentsBuilder {

    private GitHubOrderDirection direction;
    private GitHubEnvironmentOrderField field;

    private GitHubEnvironmentsBuilder() {}

    public static GitHubEnvironmentsBuilder builder() {
        return new GitHubEnvironmentsBuilder();
    }

    public static GitHubEnvironmentsBuilder builder(final GitHubEnvironments from) {
        return new GitHubEnvironmentsBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubEnvironmentsBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubEnvironmentsBuilder field(final GitHubEnvironmentOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubEnvironments build() {
        return new GitHubEnvironments(direction, field);
    }
}
