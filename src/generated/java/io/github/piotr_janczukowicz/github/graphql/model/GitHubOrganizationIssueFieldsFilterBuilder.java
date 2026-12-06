package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationIssueFieldsFilterBuilder {

    private GitHubIssueFieldOrder orderBy;

    private GitHubOrganizationIssueFieldsFilterBuilder() {}

    public static GitHubOrganizationIssueFieldsFilterBuilder builder() {
        return new GitHubOrganizationIssueFieldsFilterBuilder();
    }

    public static GitHubOrganizationIssueFieldsFilterBuilder builder(final GitHubOrganizationIssueFieldsFilter from) {
        return new GitHubOrganizationIssueFieldsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationIssueFieldsFilterBuilder orderBy(final GitHubIssueFieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationIssueFieldsFilter build() {
        return new GitHubOrganizationIssueFieldsFilter(orderBy);
    }
}
