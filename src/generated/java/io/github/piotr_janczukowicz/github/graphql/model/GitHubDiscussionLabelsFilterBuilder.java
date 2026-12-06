package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDiscussionLabelsFilterBuilder {

    private GitHubLabelOrder orderBy;

    private GitHubDiscussionLabelsFilterBuilder() {}

    public static GitHubDiscussionLabelsFilterBuilder builder() {
        return new GitHubDiscussionLabelsFilterBuilder();
    }

    public static GitHubDiscussionLabelsFilterBuilder builder(final GitHubDiscussionLabelsFilter from) {
        return new GitHubDiscussionLabelsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubDiscussionLabelsFilterBuilder orderBy(final GitHubLabelOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubDiscussionLabelsFilter build() {
        return new GitHubDiscussionLabelsFilter(orderBy);
    }
}
