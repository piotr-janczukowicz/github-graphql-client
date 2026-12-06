package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubStarOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubStarOrderField field;

    private GitHubStarOrderBuilder() {}

    public static GitHubStarOrderBuilder builder() {
        return new GitHubStarOrderBuilder();
    }

    public static GitHubStarOrderBuilder builder(final GitHubStarOrder from) {
        return new GitHubStarOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubStarOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubStarOrderBuilder field(final GitHubStarOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubStarOrder build() {
        return new GitHubStarOrder(direction, field);
    }
}
