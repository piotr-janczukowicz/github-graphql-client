package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseUserAccountEnterpriseInstallationsFilter(
        @Nullable GitHubEnterpriseServerInstallationOrder orderBy,
        @Nullable String query,
        @Nullable GitHubEnterpriseUserAccountMembershipRole role) {}
