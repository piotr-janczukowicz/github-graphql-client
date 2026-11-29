package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record OrganizationSponsorshipsAsMaintainerFilter(
        @Nullable Boolean activeOnly,
        @Nullable Boolean includePrivate,
        @Nullable SponsorshipOrder orderBy) {}
