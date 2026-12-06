package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitHubContributionsCollectionTotalRepositoriesWithContributedIssuesFilter(
        @Nullable Boolean excludeFirst, @Nullable Boolean excludePopular) {}
