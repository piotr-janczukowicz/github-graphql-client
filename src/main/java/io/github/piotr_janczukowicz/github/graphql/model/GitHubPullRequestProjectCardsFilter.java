package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubPullRequestProjectCardsFilter(@Nullable List<GitHubProjectCardArchivedState> archivedStates) {
    public GitHubPullRequestProjectCardsFilter {
        archivedStates = ListUtils.copy(archivedStates);
    }
}
