package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationRepositoryFilterBuilder {

    private Boolean followRenames;

    private GitHubOrganizationRepositoryFilterBuilder() {}

    public static GitHubOrganizationRepositoryFilterBuilder builder() {
        return new GitHubOrganizationRepositoryFilterBuilder();
    }

    public static GitHubOrganizationRepositoryFilterBuilder builder(final GitHubOrganizationRepositoryFilter from) {
        return new GitHubOrganizationRepositoryFilterBuilder()
                .followRenames(from.followRenames());
    }

    public GitHubOrganizationRepositoryFilterBuilder followRenames(final Boolean followRenames) {
        this.followRenames = followRenames;
        return this;
    }

    public GitHubOrganizationRepositoryFilter build() {
        return new GitHubOrganizationRepositoryFilter(followRenames);
    }
}
