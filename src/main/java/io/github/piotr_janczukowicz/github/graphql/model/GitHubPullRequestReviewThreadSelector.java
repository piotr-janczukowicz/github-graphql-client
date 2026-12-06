package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPullRequestReviewThreadSelector {

    <R extends @Nullable Object> Connection<R> comments(
            Paging paging,
            GitHubPullRequestReviewThreadCommentsFilter filter,
            Function<GitHubPullRequestReviewCommentSelector, R> selection);

    <R extends @Nullable Object> Connection<R> comments(
            Paging paging, Function<GitHubPullRequestReviewCommentSelector, R> selection);

    GitHubDiffSide diffSide();

    String id();

    boolean isCollapsed();

    boolean isOutdated();

    boolean isResolved();

    @Nullable Integer line();

    @Nullable Integer originalLine();

    @Nullable Integer originalStartLine();

    String path();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    @Nullable GitHubPullRequestReviewThreadResolutionReason resolutionReason();

    <R extends @Nullable Object> @Nullable R resolvedBy(Function<GitHubUserSelector, R> selection);

    @Nullable GitHubDiffSide startDiffSide();

    @Nullable Integer startLine();

    GitHubPullRequestReviewThreadSubjectType subjectType();

    boolean viewerCanReply();

    boolean viewerCanResolve();

    boolean viewerCanUnresolve();
}
