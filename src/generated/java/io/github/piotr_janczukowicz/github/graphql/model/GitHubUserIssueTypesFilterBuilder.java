package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserIssueTypesFilterBuilder {

    private GitHubIssueTypeOrder orderBy;

    private GitHubUserIssueTypesFilterBuilder() {}

    public static GitHubUserIssueTypesFilterBuilder builder() {
        return new GitHubUserIssueTypesFilterBuilder();
    }

    public static GitHubUserIssueTypesFilterBuilder builder(final GitHubUserIssueTypesFilter from) {
        return new GitHubUserIssueTypesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubUserIssueTypesFilterBuilder orderBy(final GitHubIssueTypeOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserIssueTypesFilter build() {
        return new GitHubUserIssueTypesFilter(orderBy);
    }
}
