package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryIssueTypesFilterBuilder {

    private GitHubIssueTypeOrder orderBy;

    private GitHubRepositoryIssueTypesFilterBuilder() {}

    public static GitHubRepositoryIssueTypesFilterBuilder builder() {
        return new GitHubRepositoryIssueTypesFilterBuilder();
    }

    public static GitHubRepositoryIssueTypesFilterBuilder builder(final GitHubRepositoryIssueTypesFilter from) {
        return new GitHubRepositoryIssueTypesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubRepositoryIssueTypesFilterBuilder orderBy(final GitHubIssueTypeOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryIssueTypesFilter build() {
        return new GitHubRepositoryIssueTypesFilter(orderBy);
    }
}
