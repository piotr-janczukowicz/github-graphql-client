package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDiscussionPollOptionsFilterBuilder {

    private GitHubDiscussionPollOptionOrder orderBy;

    private GitHubDiscussionPollOptionsFilterBuilder() {}

    public static GitHubDiscussionPollOptionsFilterBuilder builder() {
        return new GitHubDiscussionPollOptionsFilterBuilder();
    }

    public static GitHubDiscussionPollOptionsFilterBuilder builder(final GitHubDiscussionPollOptionsFilter from) {
        return new GitHubDiscussionPollOptionsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubDiscussionPollOptionsFilterBuilder orderBy(final GitHubDiscussionPollOptionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubDiscussionPollOptionsFilter build() {
        return new GitHubDiscussionPollOptionsFilter(orderBy);
    }
}
