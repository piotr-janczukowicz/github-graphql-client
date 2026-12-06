package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryPinnedIssueFieldsFilterBuilder {

    private GitHubPinnedIssueFieldOrder orderBy;

    private GitHubRepositoryPinnedIssueFieldsFilterBuilder() {}

    public static GitHubRepositoryPinnedIssueFieldsFilterBuilder builder() {
        return new GitHubRepositoryPinnedIssueFieldsFilterBuilder();
    }

    public static GitHubRepositoryPinnedIssueFieldsFilterBuilder builder(final GitHubRepositoryPinnedIssueFieldsFilter from) {
        return new GitHubRepositoryPinnedIssueFieldsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubRepositoryPinnedIssueFieldsFilterBuilder orderBy(final GitHubPinnedIssueFieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryPinnedIssueFieldsFilter build() {
        return new GitHubRepositoryPinnedIssueFieldsFilter(orderBy);
    }
}
