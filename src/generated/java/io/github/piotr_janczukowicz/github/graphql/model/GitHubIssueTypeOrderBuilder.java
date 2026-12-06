package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueTypeOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubIssueTypeOrderField field;

    private GitHubIssueTypeOrderBuilder() {}

    public static GitHubIssueTypeOrderBuilder builder() {
        return new GitHubIssueTypeOrderBuilder();
    }

    public static GitHubIssueTypeOrderBuilder builder(final GitHubIssueTypeOrder from) {
        return new GitHubIssueTypeOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubIssueTypeOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubIssueTypeOrderBuilder field(final GitHubIssueTypeOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubIssueTypeOrder build() {
        return new GitHubIssueTypeOrder(direction, field);
    }
}
