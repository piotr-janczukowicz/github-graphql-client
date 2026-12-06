package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder {

    private GitHubOrganizationOrder orderBy;

    private GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder() {}

    public static GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder builder() {
        return new GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder();
    }

    public static GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder builder(final GitHubOrganizationsHovercardContextRelevantOrganizationsFilter from) {
        return new GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationsHovercardContextRelevantOrganizationsFilterBuilder orderBy(final GitHubOrganizationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationsHovercardContextRelevantOrganizationsFilter build() {
        return new GitHubOrganizationsHovercardContextRelevantOrganizationsFilter(orderBy);
    }
}
