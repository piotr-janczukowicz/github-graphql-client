package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLabelOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubLabelOrderField field;

    private GitHubLabelOrderBuilder() {}

    public static GitHubLabelOrderBuilder builder() {
        return new GitHubLabelOrderBuilder();
    }

    public static GitHubLabelOrderBuilder builder(final GitHubLabelOrder from) {
        return new GitHubLabelOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubLabelOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubLabelOrderBuilder field(final GitHubLabelOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubLabelOrder build() {
        return new GitHubLabelOrder(direction, field);
    }
}
