package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public record GitHubUserContributionsCollectionFilter(
        @Nullable Instant from,
        @Nullable String organizationID,
        @Nullable Instant to) {}
