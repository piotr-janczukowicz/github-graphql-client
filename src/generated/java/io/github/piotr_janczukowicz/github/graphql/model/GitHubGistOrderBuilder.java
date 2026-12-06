package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGistOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubGistOrderField field;

    private GitHubGistOrderBuilder() {}

    public static GitHubGistOrderBuilder builder() {
        return new GitHubGistOrderBuilder();
    }

    public static GitHubGistOrderBuilder builder(final GitHubGistOrder from) {
        return new GitHubGistOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubGistOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubGistOrderBuilder field(final GitHubGistOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubGistOrder build() {
        return new GitHubGistOrder(direction, field);
    }
}
