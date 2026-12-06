package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryMilestonesFilter(
        @Nullable GitHubMilestoneOrder orderBy,
        @Nullable String query,
        @Nullable List<GitHubMilestoneState> states) {
    public GitHubRepositoryMilestonesFilter {
        states = ListUtils.copy(states);
    }
}
