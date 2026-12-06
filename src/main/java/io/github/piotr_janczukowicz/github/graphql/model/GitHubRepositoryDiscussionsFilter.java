package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryDiscussionsFilter(
        @Nullable Boolean answered,
        @Nullable String categoryId,
        @Nullable GitHubDiscussionOrder orderBy,
        @Nullable List<GitHubDiscussionState> states) {
    public GitHubRepositoryDiscussionsFilter {
        states = ListUtils.copy(states);
    }
}
