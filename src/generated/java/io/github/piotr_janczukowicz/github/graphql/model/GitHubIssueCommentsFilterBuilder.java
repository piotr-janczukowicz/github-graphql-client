package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueCommentsFilterBuilder {

    private GitHubIssueCommentOrder orderBy;

    private GitHubIssueCommentsFilterBuilder() {}

    public static GitHubIssueCommentsFilterBuilder builder() {
        return new GitHubIssueCommentsFilterBuilder();
    }

    public static GitHubIssueCommentsFilterBuilder builder(final GitHubIssueCommentsFilter from) {
        return new GitHubIssueCommentsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubIssueCommentsFilterBuilder orderBy(final GitHubIssueCommentOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubIssueCommentsFilter build() {
        return new GitHubIssueCommentsFilter(orderBy);
    }
}
