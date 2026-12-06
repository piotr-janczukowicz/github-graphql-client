package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubProjectV2ViewVerticalGroupByFilter(
        @Nullable GitHubProjectV2FieldOrder orderBy) {}
