package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPullRequestContributionsByRepositorySelector {

    <R extends @Nullable Object> Connection<R> contributions(
            Paging paging,
            GitHubPullRequestContributionsByRepositoryContributionsFilter filter,
            Function<GitHubCreatedPullRequestContributionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> contributions(
            Paging paging, Function<GitHubCreatedPullRequestContributionSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);
}
