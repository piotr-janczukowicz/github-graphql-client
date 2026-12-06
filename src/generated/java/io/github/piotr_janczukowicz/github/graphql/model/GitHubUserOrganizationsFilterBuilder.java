package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubUserOrganizationsFilterBuilder() {}

    public static GitHubUserOrganizationsFilterBuilder builder() {
        return new GitHubUserOrganizationsFilterBuilder();
    }

    public static GitHubUserOrganizationsFilterBuilder builder(final GitHubUserOrganizationsFilter from) {
        return new GitHubUserOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubUserOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserOrganizationsFilter build() {
        return new GitHubUserOrganizationsFilter(orderBy);
    }
}
