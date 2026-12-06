package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubUserRepositoriesContributedToFilter(
        @Nullable List<GitHubRepositoryContributionType> contributionTypes,
        @Nullable Boolean hasIssues,
        @Nullable Boolean includeUserRepositories,
        @Nullable Boolean isLocked,
        @Nullable GitHubRepositoryOrder orderBy,
        @Nullable GitHubRepositoryPrivacy privacy) {
    public GitHubUserRepositoriesContributedToFilter {
        contributionTypes = ListUtils.copy(contributionTypes);
    }
}
