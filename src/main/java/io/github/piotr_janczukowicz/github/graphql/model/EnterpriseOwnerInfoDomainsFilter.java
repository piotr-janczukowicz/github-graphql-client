package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record EnterpriseOwnerInfoDomainsFilter(
        @Nullable Boolean isApproved,
        @Nullable Boolean isVerified,
        @Nullable VerifiableDomainOrder orderBy) {}
