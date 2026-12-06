package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubIssueTrackedIssuesCountFilter(@Nullable List<GitHubTrackedIssueStates> states) {
    public GitHubIssueTrackedIssuesCountFilter {
        states = ListUtils.copy(states);
    }
}
