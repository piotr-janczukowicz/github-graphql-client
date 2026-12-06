package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDiscussionPollOptionOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubDiscussionPollOptionOrderField field;

    private GitHubDiscussionPollOptionOrderBuilder() {}

    public static GitHubDiscussionPollOptionOrderBuilder builder() {
        return new GitHubDiscussionPollOptionOrderBuilder();
    }

    public static GitHubDiscussionPollOptionOrderBuilder builder(final GitHubDiscussionPollOptionOrder from) {
        return new GitHubDiscussionPollOptionOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubDiscussionPollOptionOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubDiscussionPollOptionOrderBuilder field(final GitHubDiscussionPollOptionOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubDiscussionPollOptionOrder build() {
        return new GitHubDiscussionPollOptionOrder(direction, field);
    }
}
