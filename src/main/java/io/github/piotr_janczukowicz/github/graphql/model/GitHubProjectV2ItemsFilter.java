package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubProjectV2ItemsFilter(
        @Nullable List<GitHubProjectV2ItemArchivedState> archivedStates,
        @Nullable GitHubProjectV2ItemOrder orderBy,
        @Nullable String query) {
    public GitHubProjectV2ItemsFilter {
        archivedStates = ListUtils.copy(archivedStates);
    }
}
