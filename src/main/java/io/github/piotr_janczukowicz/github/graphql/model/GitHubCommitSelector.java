package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubCommitSelector {

    String abbreviatedOid();

    int additions();

    <R extends @Nullable Object> Connection<R> associatedPullRequests(
            Paging paging,
            GitHubCommitAssociatedPullRequestsFilter filter,
            Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> Connection<R> associatedPullRequests(
            Paging paging, Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R author(Function<GitHubGitActorSelector, R> selection);

    boolean authoredByCommitter();

    Instant authoredDate();

    <R extends @Nullable Object> Connection<R> authors(Paging paging, Function<GitHubGitActorSelector, R> selection);

    <R extends @Nullable Object> R blame(String path, Function<GitHubBlameSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    int changedFiles();

    @Nullable Integer changedFilesIfAvailable();

    <R extends @Nullable Object> Connection<R> checkSuites(
            Paging paging, GitHubCommitCheckSuitesFilter filter, Function<GitHubCheckSuiteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> checkSuites(
            Paging paging, Function<GitHubCheckSuiteSelector, R> selection);

    <R extends @Nullable Object> Connection<R> comments(
            Paging paging, Function<GitHubCommitCommentSelector, R> selection);

    String commitResourcePath();

    String commitUrl();

    Instant committedDate();

    boolean committedViaWeb();

    <R extends @Nullable Object> @Nullable R committer(Function<GitHubGitActorSelector, R> selection);

    int deletions();

    <R extends @Nullable Object> Connection<R> deployments(
            Paging paging, GitHubCommitDeploymentsFilter filter, Function<GitHubDeploymentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> deployments(
            Paging paging, Function<GitHubDeploymentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R file(String path, Function<GitHubTreeEntrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> history(
            Paging paging, GitHubCommitHistoryFilter filter, Function<GitHubCommitSelector, R> selection);

    <R extends @Nullable Object> Connection<R> history(Paging paging, Function<GitHubCommitSelector, R> selection);

    String id();

    String message();

    String messageBody();

    String messageBodyHTML();

    String messageHeadline();

    String messageHeadlineHTML();

    String oid();

    <R extends @Nullable Object> @Nullable R onBehalfOf(Function<GitHubOrganizationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> parents(Paging paging, Function<GitHubCommitSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Instant pushedDate();

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    <R extends @Nullable Object> @Nullable R signature(Function<GitHubGitSignatureSelector, R> selection);

    <R extends @Nullable Object> @Nullable R status(Function<GitHubStatusSelector, R> selection);

    <R extends @Nullable Object> @Nullable R statusCheckRollup(Function<GitHubStatusCheckRollupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> submodules(
            Paging paging, Function<GitHubSubmoduleSelector, R> selection);

    String tarballUrl();

    <R extends @Nullable Object> R tree(Function<GitHubTreeSelector, R> selection);

    String treeResourcePath();

    String treeUrl();

    String url();

    boolean viewerCanSubscribe();

    @Nullable GitHubSubscriptionState viewerSubscription();

    String zipballUrl();
}
