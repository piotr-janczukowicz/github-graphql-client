package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubOrganizationIdentityProviderExternalIdentitiesFilter(
        @Nullable String login,
        @Nullable Boolean membersOnly,
        @Nullable String userName) {}
