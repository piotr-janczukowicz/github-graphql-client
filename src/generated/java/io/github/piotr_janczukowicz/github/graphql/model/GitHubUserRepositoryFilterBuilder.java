package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserRepositoryFilterBuilder {

    private Boolean followRenames;

    private GitHubUserRepositoryFilterBuilder() {}

    public static GitHubUserRepositoryFilterBuilder builder() {
        return new GitHubUserRepositoryFilterBuilder();
    }

    public static GitHubUserRepositoryFilterBuilder builder(final GitHubUserRepositoryFilter from) {
        return new GitHubUserRepositoryFilterBuilder()
                .followRenames(from.followRenames());
    }

    public GitHubUserRepositoryFilterBuilder followRenames(final Boolean followRenames) {
        this.followRenames = followRenames;
        return this;
    }

    public GitHubUserRepositoryFilter build() {
        return new GitHubUserRepositoryFilter(followRenames);
    }
}
