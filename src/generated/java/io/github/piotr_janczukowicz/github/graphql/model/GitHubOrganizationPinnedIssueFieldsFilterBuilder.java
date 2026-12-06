package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationPinnedIssueFieldsFilterBuilder {

    private GitHubPinnedIssueFieldOrder orderBy;

    private GitHubOrganizationPinnedIssueFieldsFilterBuilder() {}

    public static GitHubOrganizationPinnedIssueFieldsFilterBuilder builder() {
        return new GitHubOrganizationPinnedIssueFieldsFilterBuilder();
    }

    public static GitHubOrganizationPinnedIssueFieldsFilterBuilder builder(final GitHubOrganizationPinnedIssueFieldsFilter from) {
        return new GitHubOrganizationPinnedIssueFieldsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationPinnedIssueFieldsFilterBuilder orderBy(final GitHubPinnedIssueFieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationPinnedIssueFieldsFilter build() {
        return new GitHubOrganizationPinnedIssueFieldsFilter(orderBy);
    }
}
