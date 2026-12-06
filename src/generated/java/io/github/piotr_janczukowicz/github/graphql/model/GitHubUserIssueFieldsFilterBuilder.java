package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserIssueFieldsFilterBuilder {

    private GitHubIssueFieldOrder orderBy;

    private GitHubUserIssueFieldsFilterBuilder() {}

    public static GitHubUserIssueFieldsFilterBuilder builder() {
        return new GitHubUserIssueFieldsFilterBuilder();
    }

    public static GitHubUserIssueFieldsFilterBuilder builder(final GitHubUserIssueFieldsFilter from) {
        return new GitHubUserIssueFieldsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubUserIssueFieldsFilterBuilder orderBy(final GitHubIssueFieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserIssueFieldsFilter build() {
        return new GitHubUserIssueFieldsFilter(orderBy);
    }
}
