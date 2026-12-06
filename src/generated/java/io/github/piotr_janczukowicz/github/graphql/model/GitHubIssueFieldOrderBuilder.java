package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueFieldOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubIssueFieldOrderField field;

    private GitHubIssueFieldOrderBuilder() {}

    public static GitHubIssueFieldOrderBuilder builder() {
        return new GitHubIssueFieldOrderBuilder();
    }

    public static GitHubIssueFieldOrderBuilder builder(final GitHubIssueFieldOrder from) {
        return new GitHubIssueFieldOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubIssueFieldOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubIssueFieldOrderBuilder field(final GitHubIssueFieldOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubIssueFieldOrder build() {
        return new GitHubIssueFieldOrder(direction, field);
    }
}
