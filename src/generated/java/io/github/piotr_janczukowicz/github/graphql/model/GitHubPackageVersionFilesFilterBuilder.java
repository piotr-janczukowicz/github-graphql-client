package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPackageVersionFilesFilterBuilder {

    private GitHubPackageFileOrder orderBy;

    private GitHubPackageVersionFilesFilterBuilder() {}

    public static GitHubPackageVersionFilesFilterBuilder builder() {
        return new GitHubPackageVersionFilesFilterBuilder();
    }

    public static GitHubPackageVersionFilesFilterBuilder builder(final GitHubPackageVersionFilesFilter from) {
        return new GitHubPackageVersionFilesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubPackageVersionFilesFilterBuilder orderBy(final GitHubPackageFileOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubPackageVersionFilesFilter build() {
        return new GitHubPackageVersionFilesFilter(orderBy);
    }
}
