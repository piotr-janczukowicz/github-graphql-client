package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseOwnerInfoPendingUnaffiliatedMemberInvitationsFilter(
        @Nullable GitHubEnterpriseMemberInvitationOrder orderBy,
        @Nullable String query) {}
