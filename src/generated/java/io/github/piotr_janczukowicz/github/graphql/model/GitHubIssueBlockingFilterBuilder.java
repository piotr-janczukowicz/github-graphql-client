package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueBlockingFilterBuilder {

    private GitHubIssueDependencyOrder orderBy;

    private GitHubIssueBlockingFilterBuilder() {}

    public static GitHubIssueBlockingFilterBuilder builder() {
        return new GitHubIssueBlockingFilterBuilder();
    }

    public static GitHubIssueBlockingFilterBuilder builder(final GitHubIssueBlockingFilter from) {
        return new GitHubIssueBlockingFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubIssueBlockingFilterBuilder orderBy(final GitHubIssueDependencyOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubIssueBlockingFilter build() {
        return new GitHubIssueBlockingFilter(orderBy);
    }
}
