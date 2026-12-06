package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubPullRequestOrderField field;

    private GitHubPullRequestOrderBuilder() {}

    public static GitHubPullRequestOrderBuilder builder() {
        return new GitHubPullRequestOrderBuilder();
    }

    public static GitHubPullRequestOrderBuilder builder(final GitHubPullRequestOrder from) {
        return new GitHubPullRequestOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubPullRequestOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubPullRequestOrderBuilder field(final GitHubPullRequestOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubPullRequestOrder build() {
        return new GitHubPullRequestOrder(direction, field);
    }
}
