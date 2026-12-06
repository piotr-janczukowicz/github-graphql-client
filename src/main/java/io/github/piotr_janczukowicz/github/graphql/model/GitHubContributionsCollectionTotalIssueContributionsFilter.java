package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubContributionsCollectionTotalIssueContributionsFilter(
        @Nullable Boolean excludeFirst, @Nullable Boolean excludePopular) {}
