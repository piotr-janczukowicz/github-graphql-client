package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubQuerySponsorablesFilter(
        @Nullable GitHubSecurityAdvisoryEcosystem dependencyEcosystem,
        @Nullable GitHubDependencyGraphEcosystem ecosystem,
        @Nullable Boolean onlyDependencies,
        @Nullable GitHubSponsorableOrder orderBy,
        @Nullable String orgLoginForDependencies) {}
