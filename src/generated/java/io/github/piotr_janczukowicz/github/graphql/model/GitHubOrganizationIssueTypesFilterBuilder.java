package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationIssueTypesFilterBuilder {

    private GitHubIssueTypeOrder orderBy;

    private GitHubOrganizationIssueTypesFilterBuilder() {}

    public static GitHubOrganizationIssueTypesFilterBuilder builder() {
        return new GitHubOrganizationIssueTypesFilterBuilder();
    }

    public static GitHubOrganizationIssueTypesFilterBuilder builder(final GitHubOrganizationIssueTypesFilter from) {
        return new GitHubOrganizationIssueTypesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationIssueTypesFilterBuilder orderBy(final GitHubIssueTypeOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationIssueTypesFilter build() {
        return new GitHubOrganizationIssueTypesFilter(orderBy);
    }
}
