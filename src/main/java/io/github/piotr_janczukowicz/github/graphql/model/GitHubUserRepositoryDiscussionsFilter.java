package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubUserRepositoryDiscussionsFilter(
        @Nullable Boolean answered,
        @Nullable GitHubDiscussionOrder orderBy,
        @Nullable String repositoryId,
        @Nullable List<GitHubDiscussionState> states) {
    public GitHubUserRepositoryDiscussionsFilter {
        states = ListUtils.copy(states);
    }
}
