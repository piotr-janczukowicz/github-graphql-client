package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubRepositoryCollaboratorsFilter(
        @Nullable GitHubCollaboratorAffiliation affiliation,
        @Nullable String login,
        @Nullable String query) {}
