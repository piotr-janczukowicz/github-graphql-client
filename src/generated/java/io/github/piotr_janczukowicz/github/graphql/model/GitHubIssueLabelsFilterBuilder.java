package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueLabelsFilterBuilder {

    private GitHubLabelOrder orderBy;

    private GitHubIssueLabelsFilterBuilder() {}

    public static GitHubIssueLabelsFilterBuilder builder() {
        return new GitHubIssueLabelsFilterBuilder();
    }

    public static GitHubIssueLabelsFilterBuilder builder(final GitHubIssueLabelsFilter from) {
        return new GitHubIssueLabelsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubIssueLabelsFilterBuilder orderBy(final GitHubLabelOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubIssueLabelsFilter build() {
        return new GitHubIssueLabelsFilter(orderBy);
    }
}
