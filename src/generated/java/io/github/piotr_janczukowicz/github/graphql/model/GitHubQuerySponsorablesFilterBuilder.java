package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubQuerySponsorablesFilterBuilder {

    private GitHubSecurityAdvisoryEcosystem dependencyEcosystem;
    private GitHubDependencyGraphEcosystem ecosystem;
    private Boolean onlyDependencies;
    private GitHubSponsorableOrder orderBy;
    private String orgLoginForDependencies;

    private GitHubQuerySponsorablesFilterBuilder() {}

    public static GitHubQuerySponsorablesFilterBuilder builder() {
        return new GitHubQuerySponsorablesFilterBuilder();
    }

    public static GitHubQuerySponsorablesFilterBuilder builder(final GitHubQuerySponsorablesFilter from) {
        return new GitHubQuerySponsorablesFilterBuilder()
                .dependencyEcosystem(from.dependencyEcosystem())
                .ecosystem(from.ecosystem())
                .onlyDependencies(from.onlyDependencies())
                .orderBy(from.orderBy())
                .orgLoginForDependencies(from.orgLoginForDependencies());
    }

    public GitHubQuerySponsorablesFilterBuilder dependencyEcosystem(final GitHubSecurityAdvisoryEcosystem dependencyEcosystem) {
        this.dependencyEcosystem = dependencyEcosystem;
        return this;
    }

    public GitHubQuerySponsorablesFilterBuilder ecosystem(final GitHubDependencyGraphEcosystem ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubQuerySponsorablesFilterBuilder onlyDependencies(final Boolean onlyDependencies) {
        this.onlyDependencies = onlyDependencies;
        return this;
    }

    public GitHubQuerySponsorablesFilterBuilder orderBy(final GitHubSponsorableOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubQuerySponsorablesFilterBuilder orgLoginForDependencies(final String orgLoginForDependencies) {
        this.orgLoginForDependencies = orgLoginForDependencies;
        return this;
    }

    public GitHubQuerySponsorablesFilter build() {
        return new GitHubQuerySponsorablesFilter(dependencyEcosystem, ecosystem, onlyDependencies, orderBy, orgLoginForDependencies);
    }
}
