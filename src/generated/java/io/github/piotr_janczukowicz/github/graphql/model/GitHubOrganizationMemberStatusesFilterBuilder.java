package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationMemberStatusesFilterBuilder {

    private GitHubUserStatusOrder orderBy;

    private GitHubOrganizationMemberStatusesFilterBuilder() {}

    public static GitHubOrganizationMemberStatusesFilterBuilder builder() {
        return new GitHubOrganizationMemberStatusesFilterBuilder();
    }

    public static GitHubOrganizationMemberStatusesFilterBuilder builder(final GitHubOrganizationMemberStatusesFilter from) {
        return new GitHubOrganizationMemberStatusesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationMemberStatusesFilterBuilder orderBy(final GitHubUserStatusOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationMemberStatusesFilter build() {
        return new GitHubOrganizationMemberStatusesFilter(orderBy);
    }
}
