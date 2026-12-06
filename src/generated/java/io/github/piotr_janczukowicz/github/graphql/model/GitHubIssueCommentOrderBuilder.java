package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueCommentOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubIssueCommentOrderField field;

    private GitHubIssueCommentOrderBuilder() {}

    public static GitHubIssueCommentOrderBuilder builder() {
        return new GitHubIssueCommentOrderBuilder();
    }

    public static GitHubIssueCommentOrderBuilder builder(final GitHubIssueCommentOrder from) {
        return new GitHubIssueCommentOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubIssueCommentOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubIssueCommentOrderBuilder field(final GitHubIssueCommentOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubIssueCommentOrder build() {
        return new GitHubIssueCommentOrder(direction, field);
    }
}
