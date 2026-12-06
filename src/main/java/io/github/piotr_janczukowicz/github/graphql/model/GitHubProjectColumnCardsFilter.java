package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubProjectColumnCardsFilter(@Nullable List<GitHubProjectCardArchivedState> archivedStates) {
    public GitHubProjectColumnCardsFilter {
        archivedStates = ListUtils.copy(archivedStates);
    }
}
