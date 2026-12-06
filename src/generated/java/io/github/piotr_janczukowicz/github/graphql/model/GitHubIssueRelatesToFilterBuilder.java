package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueRelatesToFilterBuilder {

    private GitHubIssueRelatesToOrder orderBy;

    private GitHubIssueRelatesToFilterBuilder() {}

    public static GitHubIssueRelatesToFilterBuilder builder() {
        return new GitHubIssueRelatesToFilterBuilder();
    }

    public static GitHubIssueRelatesToFilterBuilder builder(final GitHubIssueRelatesToFilter from) {
        return new GitHubIssueRelatesToFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubIssueRelatesToFilterBuilder orderBy(final GitHubIssueRelatesToOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubIssueRelatesToFilter build() {
        return new GitHubIssueRelatesToFilter(orderBy);
    }
}
