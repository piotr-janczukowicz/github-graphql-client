package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubSponsorableSponsorsFilter(
        @Nullable GitHubSponsorOrder orderBy, @Nullable String tierId) {}
