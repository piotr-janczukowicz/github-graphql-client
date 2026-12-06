package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRefSelector {

    <R extends @Nullable Object> Connection<R> associatedPullRequests(
            Paging paging,
            GitHubRefAssociatedPullRequestsFilter filter,
            Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> associatedPullRequests(
            Paging paging, Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R branchProtectionRule(
            Function<GitHubBranchProtectionRuleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R compare(String headRef, Function<GitHubComparisonSelector, R> selection);

    String id();

    String name();

    String prefix();

    <R extends @Nullable Object> @Nullable R refUpdateRule(Function<GitHubRefUpdateRuleSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> Connection<R> rules(
            Paging paging, GitHubRefRulesFilter filter, Function<GitHubRepositoryRuleSelector, R> selection);

    <R extends @Nullable Object> Connection<R> rules(
            Paging paging, Function<GitHubRepositoryRuleSelector, R> selection);

    <R extends @Nullable Object> @Nullable R target(Function<GitHubGitObjectSelector, R> selection);
}
