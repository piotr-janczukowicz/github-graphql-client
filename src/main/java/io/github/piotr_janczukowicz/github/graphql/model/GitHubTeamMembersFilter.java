package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubTeamMembersFilter(
        @Nullable GitHubTeamMembershipType membership,
        @Nullable GitHubTeamMemberOrder orderBy,
        @Nullable String query,
        @Nullable GitHubTeamMemberRole role) {}
