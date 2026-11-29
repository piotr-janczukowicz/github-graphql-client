package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record QuerySponsorablesFilter(
        @Nullable SecurityAdvisoryEcosystem dependencyEcosystem,
        @Nullable DependencyGraphEcosystem ecosystem,
        @Nullable Boolean onlyDependencies,
        @Nullable SponsorableOrder orderBy,
        @Nullable String orgLoginForDependencies) {}
