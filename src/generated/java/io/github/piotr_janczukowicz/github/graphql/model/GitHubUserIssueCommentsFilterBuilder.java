package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserIssueCommentsFilterBuilder {

    private GitHubIssueCommentOrder orderBy;

    private GitHubUserIssueCommentsFilterBuilder() {}

    public static GitHubUserIssueCommentsFilterBuilder builder() {
        return new GitHubUserIssueCommentsFilterBuilder();
    }

    public static GitHubUserIssueCommentsFilterBuilder builder(final GitHubUserIssueCommentsFilter from) {
        return new GitHubUserIssueCommentsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubUserIssueCommentsFilterBuilder orderBy(final GitHubIssueCommentOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserIssueCommentsFilter build() {
        return new GitHubUserIssueCommentsFilter(orderBy);
    }
}
