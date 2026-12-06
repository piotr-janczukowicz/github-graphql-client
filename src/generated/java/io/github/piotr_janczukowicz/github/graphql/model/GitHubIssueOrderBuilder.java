package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubIssueOrderField field;

    private GitHubIssueOrderBuilder() {}

    public static GitHubIssueOrderBuilder builder() {
        return new GitHubIssueOrderBuilder();
    }

    public static GitHubIssueOrderBuilder builder(final GitHubIssueOrder from) {
        return new GitHubIssueOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubIssueOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubIssueOrderBuilder field(final GitHubIssueOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubIssueOrder build() {
        return new GitHubIssueOrder(direction, field);
    }
}
