package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UserContributionsCollectionFilter(
        @Nullable Instant from,
        @Nullable String organizationID,
        @Nullable Instant to) {}
