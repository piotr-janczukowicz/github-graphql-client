package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueContributionsByRepositorySelector {

    <R extends @Nullable Object> Connection<R> contributions(
            Paging paging,
            GitHubIssueContributionsByRepositoryContributionsFilter filter,
            Function<GitHubCreatedIssueContributionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> contributions(
            Paging paging, Function<GitHubCreatedIssueContributionSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);
}
