package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubStatusContextIsRequiredFilter(
        @Nullable String pullRequestId, @Nullable Integer pullRequestNumber) {}
