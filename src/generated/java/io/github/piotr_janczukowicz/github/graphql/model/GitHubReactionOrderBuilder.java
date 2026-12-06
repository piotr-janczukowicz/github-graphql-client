package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReactionOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubReactionOrderField field;

    private GitHubReactionOrderBuilder() {}

    public static GitHubReactionOrderBuilder builder() {
        return new GitHubReactionOrderBuilder();
    }

    public static GitHubReactionOrderBuilder builder(final GitHubReactionOrder from) {
        return new GitHubReactionOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubReactionOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubReactionOrderBuilder field(final GitHubReactionOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubReactionOrder build() {
        return new GitHubReactionOrder(direction, field);
    }
}
