package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseOwnerInfoPendingAdminInvitationsFilter(
        @Nullable GitHubEnterpriseAdministratorInvitationOrder orderBy,
        @Nullable String query,
        @Nullable GitHubEnterpriseAdministratorRole role) {}
