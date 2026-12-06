package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryEnvironmentsFilter(
        @Nullable List<String> names,
        @Nullable GitHubEnvironments orderBy,
        @Nullable GitHubEnvironmentPinnedFilterField pinnedEnvironmentFilter) {
    public GitHubRepositoryEnvironmentsFilter {
        names = ListUtils.copy(names);
    }
}
