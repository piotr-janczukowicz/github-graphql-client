package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryDependencyGraphManifestsFilterBuilder {

    private String dependenciesAfter;
    private Integer dependenciesFirst;
    private Boolean withDependencies;

    private GitHubRepositoryDependencyGraphManifestsFilterBuilder() {}

    public static GitHubRepositoryDependencyGraphManifestsFilterBuilder builder() {
        return new GitHubRepositoryDependencyGraphManifestsFilterBuilder();
    }

    public static GitHubRepositoryDependencyGraphManifestsFilterBuilder builder(final GitHubRepositoryDependencyGraphManifestsFilter from) {
        return new GitHubRepositoryDependencyGraphManifestsFilterBuilder()
                .dependenciesAfter(from.dependenciesAfter())
                .dependenciesFirst(from.dependenciesFirst())
                .withDependencies(from.withDependencies());
    }

    public GitHubRepositoryDependencyGraphManifestsFilterBuilder dependenciesAfter(final String dependenciesAfter) {
        this.dependenciesAfter = dependenciesAfter;
        return this;
    }

    public GitHubRepositoryDependencyGraphManifestsFilterBuilder dependenciesFirst(final Integer dependenciesFirst) {
        this.dependenciesFirst = dependenciesFirst;
        return this;
    }

    public GitHubRepositoryDependencyGraphManifestsFilterBuilder withDependencies(final Boolean withDependencies) {
        this.withDependencies = withDependencies;
        return this;
    }

    public GitHubRepositoryDependencyGraphManifestsFilter build() {
        return new GitHubRepositoryDependencyGraphManifestsFilter(dependenciesAfter, dependenciesFirst, withDependencies);
    }
}
