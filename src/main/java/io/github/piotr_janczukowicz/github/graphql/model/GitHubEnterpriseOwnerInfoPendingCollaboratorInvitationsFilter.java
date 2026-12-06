package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseOwnerInfoPendingCollaboratorInvitationsFilter(
        @Nullable GitHubRepositoryInvitationOrder orderBy,
        @Nullable String query) {}
