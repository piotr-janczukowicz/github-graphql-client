package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryReleasesFilterBuilder {

    private GitHubReleaseOrder orderBy;

    private GitHubRepositoryReleasesFilterBuilder() {}

    public static GitHubRepositoryReleasesFilterBuilder builder() {
        return new GitHubRepositoryReleasesFilterBuilder();
    }

    public static GitHubRepositoryReleasesFilterBuilder builder(final GitHubRepositoryReleasesFilter from) {
        return new GitHubRepositoryReleasesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubRepositoryReleasesFilterBuilder orderBy(final GitHubReleaseOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryReleasesFilter build() {
        return new GitHubRepositoryReleasesFilter(orderBy);
    }
}
