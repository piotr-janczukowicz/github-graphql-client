package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseIdentityProviderExternalIdentitiesFilter(
        @Nullable String login,
        @Nullable Boolean membersOnly,
        @Nullable String userName) {}
