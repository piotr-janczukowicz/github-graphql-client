package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueBlockedByFilterBuilder {

    private GitHubIssueDependencyOrder orderBy;

    private GitHubIssueBlockedByFilterBuilder() {}

    public static GitHubIssueBlockedByFilterBuilder builder() {
        return new GitHubIssueBlockedByFilterBuilder();
    }

    public static GitHubIssueBlockedByFilterBuilder builder(final GitHubIssueBlockedByFilter from) {
        return new GitHubIssueBlockedByFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubIssueBlockedByFilterBuilder orderBy(final GitHubIssueDependencyOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubIssueBlockedByFilter build() {
        return new GitHubIssueBlockedByFilter(orderBy);
    }
}
