package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestCommentsFilterBuilder {

    private GitHubIssueCommentOrder orderBy;

    private GitHubPullRequestCommentsFilterBuilder() {}

    public static GitHubPullRequestCommentsFilterBuilder builder() {
        return new GitHubPullRequestCommentsFilterBuilder();
    }

    public static GitHubPullRequestCommentsFilterBuilder builder(final GitHubPullRequestCommentsFilter from) {
        return new GitHubPullRequestCommentsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubPullRequestCommentsFilterBuilder orderBy(final GitHubIssueCommentOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubPullRequestCommentsFilter build() {
        return new GitHubPullRequestCommentsFilter(orderBy);
    }
}
