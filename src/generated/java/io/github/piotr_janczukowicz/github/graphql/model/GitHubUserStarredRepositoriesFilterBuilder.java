package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserStarredRepositoriesFilterBuilder {

    private GitHubStarOrder orderBy;
    private Boolean ownedByViewer;

    private GitHubUserStarredRepositoriesFilterBuilder() {}

    public static GitHubUserStarredRepositoriesFilterBuilder builder() {
        return new GitHubUserStarredRepositoriesFilterBuilder();
    }

    public static GitHubUserStarredRepositoriesFilterBuilder builder(final GitHubUserStarredRepositoriesFilter from) {
        return new GitHubUserStarredRepositoriesFilterBuilder()
                .orderBy(from.orderBy())
                .ownedByViewer(from.ownedByViewer());
    }

    public GitHubUserStarredRepositoriesFilterBuilder orderBy(final GitHubStarOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserStarredRepositoriesFilterBuilder ownedByViewer(final Boolean ownedByViewer) {
        this.ownedByViewer = ownedByViewer;
        return this;
    }

    public GitHubUserStarredRepositoriesFilter build() {
        return new GitHubUserStarredRepositoriesFilter(orderBy, ownedByViewer);
    }
}
