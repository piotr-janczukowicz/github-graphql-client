package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CheckSuiteMatchingPullRequestsFilter(
        @Nullable String baseRefName,
        @Nullable String headRefName,
        @Nullable List<String> labels,
        @Nullable IssueOrder orderBy,
        @Nullable List<PullRequestState> states) {
    public CheckSuiteMatchingPullRequestsFilter {
        labels = ListUtils.copy(labels);
        states = ListUtils.copy(states);
    }
}
