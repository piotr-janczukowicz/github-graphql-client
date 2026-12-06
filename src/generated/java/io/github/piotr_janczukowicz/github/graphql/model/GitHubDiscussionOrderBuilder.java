package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDiscussionOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubDiscussionOrderField field;

    private GitHubDiscussionOrderBuilder() {}

    public static GitHubDiscussionOrderBuilder builder() {
        return new GitHubDiscussionOrderBuilder();
    }

    public static GitHubDiscussionOrderBuilder builder(final GitHubDiscussionOrder from) {
        return new GitHubDiscussionOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubDiscussionOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubDiscussionOrderBuilder field(final GitHubDiscussionOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubDiscussionOrder build() {
        return new GitHubDiscussionOrder(direction, field);
    }
}
