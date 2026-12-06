package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubOrganizationSponsorsFilter(
        @Nullable GitHubSponsorOrder orderBy, @Nullable String tierId) {}
