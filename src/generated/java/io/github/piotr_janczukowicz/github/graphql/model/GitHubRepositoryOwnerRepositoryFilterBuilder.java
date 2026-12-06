package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryOwnerRepositoryFilterBuilder {

    private Boolean followRenames;

    private GitHubRepositoryOwnerRepositoryFilterBuilder() {}

    public static GitHubRepositoryOwnerRepositoryFilterBuilder builder() {
        return new GitHubRepositoryOwnerRepositoryFilterBuilder();
    }

    public static GitHubRepositoryOwnerRepositoryFilterBuilder builder(final GitHubRepositoryOwnerRepositoryFilter from) {
        return new GitHubRepositoryOwnerRepositoryFilterBuilder()
                .followRenames(from.followRenames());
    }

    public GitHubRepositoryOwnerRepositoryFilterBuilder followRenames(final Boolean followRenames) {
        this.followRenames = followRenames;
        return this;
    }

    public GitHubRepositoryOwnerRepositoryFilter build() {
        return new GitHubRepositoryOwnerRepositoryFilter(followRenames);
    }
}
