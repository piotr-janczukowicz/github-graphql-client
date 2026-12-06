package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueRelatesToOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubIssueRelatesToOrderField field;

    private GitHubIssueRelatesToOrderBuilder() {}

    public static GitHubIssueRelatesToOrderBuilder builder() {
        return new GitHubIssueRelatesToOrderBuilder();
    }

    public static GitHubIssueRelatesToOrderBuilder builder(final GitHubIssueRelatesToOrder from) {
        return new GitHubIssueRelatesToOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubIssueRelatesToOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubIssueRelatesToOrderBuilder field(final GitHubIssueRelatesToOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubIssueRelatesToOrder build() {
        return new GitHubIssueRelatesToOrder(direction, field);
    }
}
