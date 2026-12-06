package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubUserProjectsFilter(
        @Nullable GitHubProjectOrder orderBy,
        @Nullable String search,
        @Nullable List<GitHubProjectState> states) {
    public GitHubUserProjectsFilter {
        states = ListUtils.copy(states);
    }
}
