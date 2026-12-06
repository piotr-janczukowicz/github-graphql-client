package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryPullRequestsFilter(
        @Nullable String baseRefName,
        @Nullable String headRefName,
        @Nullable List<String> labels,
        @Nullable GitHubIssueOrder orderBy,
        @Nullable List<GitHubPullRequestState> states) {
    public GitHubRepositoryPullRequestsFilter {
        labels = ListUtils.copy(labels);
        states = ListUtils.copy(states);
    }
}
