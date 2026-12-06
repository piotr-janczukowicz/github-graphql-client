package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseOwnerInfoDomainsFilter(
        @Nullable Boolean isApproved,
        @Nullable Boolean isVerified,
        @Nullable GitHubVerifiableDomainOrder orderBy) {}
