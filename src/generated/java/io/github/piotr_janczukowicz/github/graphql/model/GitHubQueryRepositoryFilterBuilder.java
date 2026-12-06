package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubQueryRepositoryFilterBuilder {

    private Boolean followRenames;

    private GitHubQueryRepositoryFilterBuilder() {}

    public static GitHubQueryRepositoryFilterBuilder builder() {
        return new GitHubQueryRepositoryFilterBuilder();
    }

    public static GitHubQueryRepositoryFilterBuilder builder(final GitHubQueryRepositoryFilter from) {
        return new GitHubQueryRepositoryFilterBuilder()
                .followRenames(from.followRenames());
    }

    public GitHubQueryRepositoryFilterBuilder followRenames(final Boolean followRenames) {
        this.followRenames = followRenames;
        return this;
    }

    public GitHubQueryRepositoryFilter build() {
        return new GitHubQueryRepositoryFilter(followRenames);
    }
}
