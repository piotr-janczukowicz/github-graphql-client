package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserPinnedIssueFieldsFilterBuilder {

    private GitHubPinnedIssueFieldOrder orderBy;

    private GitHubUserPinnedIssueFieldsFilterBuilder() {}

    public static GitHubUserPinnedIssueFieldsFilterBuilder builder() {
        return new GitHubUserPinnedIssueFieldsFilterBuilder();
    }

    public static GitHubUserPinnedIssueFieldsFilterBuilder builder(final GitHubUserPinnedIssueFieldsFilter from) {
        return new GitHubUserPinnedIssueFieldsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubUserPinnedIssueFieldsFilterBuilder orderBy(final GitHubPinnedIssueFieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserPinnedIssueFieldsFilter build() {
        return new GitHubUserPinnedIssueFieldsFilter(orderBy);
    }
}
