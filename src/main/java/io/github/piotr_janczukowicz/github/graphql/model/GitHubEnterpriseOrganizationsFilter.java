package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseOrganizationsFilter(
        @Nullable GitHubOrganizationOrder orderBy,
        @Nullable String query,
        @Nullable GitHubRoleInOrganization viewerOrganizationRole) {}
