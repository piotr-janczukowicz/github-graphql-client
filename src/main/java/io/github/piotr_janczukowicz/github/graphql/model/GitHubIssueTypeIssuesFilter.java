package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubIssueTypeIssuesFilter(
        @Nullable GitHubIssueFilters filterBy,
        @Nullable List<String> labels,
        @Nullable GitHubIssueOrder orderBy,
        @Nullable List<GitHubIssueState> states) {
    public GitHubIssueTypeIssuesFilter {
        labels = ListUtils.copy(labels);
        states = ListUtils.copy(states);
    }
}
