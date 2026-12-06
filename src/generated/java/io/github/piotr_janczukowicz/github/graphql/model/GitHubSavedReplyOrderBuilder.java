package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSavedReplyOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubSavedReplyOrderField field;

    private GitHubSavedReplyOrderBuilder() {}

    public static GitHubSavedReplyOrderBuilder builder() {
        return new GitHubSavedReplyOrderBuilder();
    }

    public static GitHubSavedReplyOrderBuilder builder(final GitHubSavedReplyOrder from) {
        return new GitHubSavedReplyOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubSavedReplyOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubSavedReplyOrderBuilder field(final GitHubSavedReplyOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubSavedReplyOrder build() {
        return new GitHubSavedReplyOrder(direction, field);
    }
}
