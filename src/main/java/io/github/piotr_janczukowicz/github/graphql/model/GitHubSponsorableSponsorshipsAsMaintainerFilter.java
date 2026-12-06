package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubSponsorableSponsorshipsAsMaintainerFilter(
        @Nullable Boolean activeOnly,
        @Nullable Boolean includePrivate,
        @Nullable GitHubSponsorshipOrder orderBy) {}
