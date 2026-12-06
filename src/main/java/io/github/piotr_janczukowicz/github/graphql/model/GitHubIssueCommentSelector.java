package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueCommentSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitHubActorSelector, R> selection);

    GitHubCommentAuthorAssociation authorAssociation();

    String body();

    String bodyHTML();

    String bodyText();

    Instant createdAt();

    boolean createdViaEmail();

    @Nullable Integer databaseId();

    <R extends @Nullable Object> @Nullable R editor(Function<GitHubActorSelector, R> selection);

    @Nullable BigInteger fullDatabaseId();

    String id();

    boolean includesCreatedEdit();

    boolean isMinimized();

    @Nullable Boolean isPinned();

    <R extends @Nullable Object> R issue(Function<GitHubIssueSelector, R> selection);

    @Nullable Instant lastEditedAt();

    @Nullable String minimizedReason();

    @Nullable Instant pinnedAt();

    <R extends @Nullable Object> @Nullable R pinnedBy(Function<GitHubUserSelector, R> selection);

    @Nullable Instant publishedAt();

    <R extends @Nullable Object> @Nullable R pullRequest(Function<GitHubPullRequestSelector, R> selection);

    <R extends @Nullable Object> List<R> reactionGroups(Function<GitHubReactionGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(
            Paging paging, GitHubIssueCommentReactionsFilter filter, Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(Paging paging, Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    Instant updatedAt();

    String url();

    <R extends @Nullable Object> Connection<R> userContentEdits(
            Paging paging, Function<GitHubUserContentEditSelector, R> selection);

    boolean viewerCanDelete();

    boolean viewerCanMinimize();

    boolean viewerCanPin();

    boolean viewerCanReact();

    boolean viewerCanUnminimize();

    boolean viewerCanUnpin();

    boolean viewerCanUpdate();

    List<GitHubCommentCannotUpdateReason> viewerCannotUpdateReasons();

    boolean viewerDidAuthor();
}
