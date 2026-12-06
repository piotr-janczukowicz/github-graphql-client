package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPullRequestReviewCommentSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitHubActorSelector, R> selection);

    GitHubCommentAuthorAssociation authorAssociation();

    String body();

    String bodyHTML();

    String bodyText();

    <R extends @Nullable Object> @Nullable R commit(Function<GitHubCommitSelector, R> selection);

    @Nullable GitHubCopilotCodeReviewSeverity copilotCodeReviewSeverity();

    <R extends @Nullable Object> List<R> copilotCodeReviewSources(
            Function<GitHubCopilotCodeReviewSourceSelector, R> selection);

    Instant createdAt();

    boolean createdViaEmail();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    String diffHunk();

    Instant draftedAt();

    <R extends @Nullable Object> @Nullable R editor(Function<GitHubActorSelector, R> selection);

    @Nullable BigInteger fullDatabaseId();

    String id();

    boolean includesCreatedEdit();

    boolean isCopilotCodeReview();

    boolean isMinimized();

    @Nullable Instant lastEditedAt();

    @Nullable Integer line();

    @Nullable String minimizedReason();

    <R extends @Nullable Object> @Nullable R originalCommit(Function<GitHubCommitSelector, R> selection);

    @Nullable Integer originalLine();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    int originalPosition();

    @Nullable Integer originalStartLine();

    boolean outdated();

    String path();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer position();

    @Nullable Instant publishedAt();

    <R extends @Nullable Object> R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> @Nullable R pullRequestReview(Function<GitHubPullRequestReviewSelector, R> selection);

    <R extends @Nullable Object> List<R> reactionGroups(Function<GitHubReactionGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(
            Paging paging,
            GitHubPullRequestReviewCommentReactionsFilter filter,
            Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(Paging paging, Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R replyTo(Function<GitHubPullRequestReviewCommentSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    @Nullable Integer startLine();

    GitHubPullRequestReviewCommentState state();

    GitHubPullRequestReviewThreadSubjectType subjectType();

    Instant updatedAt();

    String url();

    <R extends @Nullable Object> Connection<R> userContentEdits(
            Paging paging, Function<GitHubUserContentEditSelector, R> selection);

    boolean viewerCanDelete();

    boolean viewerCanMinimize();

    boolean viewerCanReact();

    boolean viewerCanUnminimize();

    boolean viewerCanUpdate();

    List<GitHubCommentCannotUpdateReason> viewerCannotUpdateReasons();

    boolean viewerDidAuthor();
}
