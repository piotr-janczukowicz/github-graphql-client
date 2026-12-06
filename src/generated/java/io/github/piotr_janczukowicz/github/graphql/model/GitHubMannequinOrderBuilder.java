package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMannequinOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubMannequinOrderField field;

    private GitHubMannequinOrderBuilder() {}

    public static GitHubMannequinOrderBuilder builder() {
        return new GitHubMannequinOrderBuilder();
    }

    public static GitHubMannequinOrderBuilder builder(final GitHubMannequinOrder from) {
        return new GitHubMannequinOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubMannequinOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubMannequinOrderBuilder field(final GitHubMannequinOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubMannequinOrder build() {
        return new GitHubMannequinOrder(direction, field);
    }
}
