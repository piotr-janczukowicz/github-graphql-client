package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubPullRequestReviewsFilter(
        @Nullable String author, @Nullable List<GitHubPullRequestReviewState> states) {
    public GitHubPullRequestReviewsFilter {
        states = ListUtils.copy(states);
    }
}
