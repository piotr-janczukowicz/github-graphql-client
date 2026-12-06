package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPinnedIssueFieldOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubPinnedIssueFieldOrderField field;

    private GitHubPinnedIssueFieldOrderBuilder() {}

    public static GitHubPinnedIssueFieldOrderBuilder builder() {
        return new GitHubPinnedIssueFieldOrderBuilder();
    }

    public static GitHubPinnedIssueFieldOrderBuilder builder(final GitHubPinnedIssueFieldOrder from) {
        return new GitHubPinnedIssueFieldOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubPinnedIssueFieldOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubPinnedIssueFieldOrderBuilder field(final GitHubPinnedIssueFieldOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubPinnedIssueFieldOrder build() {
        return new GitHubPinnedIssueFieldOrder(direction, field);
    }
}
