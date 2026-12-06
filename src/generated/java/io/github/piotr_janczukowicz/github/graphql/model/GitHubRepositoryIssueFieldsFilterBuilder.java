package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryIssueFieldsFilterBuilder {

    private GitHubIssueFieldOrder orderBy;

    private GitHubRepositoryIssueFieldsFilterBuilder() {}

    public static GitHubRepositoryIssueFieldsFilterBuilder builder() {
        return new GitHubRepositoryIssueFieldsFilterBuilder();
    }

    public static GitHubRepositoryIssueFieldsFilterBuilder builder(final GitHubRepositoryIssueFieldsFilter from) {
        return new GitHubRepositoryIssueFieldsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubRepositoryIssueFieldsFilterBuilder orderBy(final GitHubIssueFieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryIssueFieldsFilter build() {
        return new GitHubRepositoryIssueFieldsFilter(orderBy);
    }
}
