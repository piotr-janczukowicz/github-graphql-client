package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPackageVersionsFilterBuilder {

    private GitHubPackageVersionOrder orderBy;

    private GitHubPackageVersionsFilterBuilder() {}

    public static GitHubPackageVersionsFilterBuilder builder() {
        return new GitHubPackageVersionsFilterBuilder();
    }

    public static GitHubPackageVersionsFilterBuilder builder(final GitHubPackageVersionsFilter from) {
        return new GitHubPackageVersionsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubPackageVersionsFilterBuilder orderBy(final GitHubPackageVersionOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubPackageVersionsFilter build() {
        return new GitHubPackageVersionsFilter(orderBy);
    }
}
