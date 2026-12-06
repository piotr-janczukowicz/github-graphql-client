package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDiscussionCommentSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitHubActorSelector, R> selection);

    GitHubCommentAuthorAssociation authorAssociation();

    String body();

    String bodyHTML();

    String bodyText();

    Instant createdAt();

    boolean createdViaEmail();

    @Nullable Integer databaseId();

    @Nullable Instant deletedAt();

    <R extends @Nullable Object> @Nullable R discussion(Function<GitHubDiscussionSelector, R> selection);

    <R extends @Nullable Object> @Nullable R editor(Function<GitHubActorSelector, R> selection);

    String id();

    boolean includesCreatedEdit();

    boolean isAnswer();

    boolean isMinimized();

    @Nullable Instant lastEditedAt();

    @Nullable String minimizedReason();

    @Nullable Instant publishedAt();

    <R extends @Nullable Object> List<R> reactionGroups(Function<GitHubReactionGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(
            Paging paging,
            GitHubDiscussionCommentReactionsFilter filter,
            Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(Paging paging, Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> replies(
            Paging paging, Function<GitHubDiscussionCommentSelector, R> selection);

    <R extends @Nullable Object> @Nullable R replyTo(Function<GitHubDiscussionCommentSelector, R> selection);

    String resourcePath();

    Instant updatedAt();

    int upvoteCount();

    String url();

    <R extends @Nullable Object> Connection<R> userContentEdits(
            Paging paging, Function<GitHubUserContentEditSelector, R> selection);

    boolean viewerCanDelete();

    boolean viewerCanMarkAsAnswer();

    boolean viewerCanMinimize();

    boolean viewerCanReact();

    boolean viewerCanUnmarkAsAnswer();

    boolean viewerCanUnminimize();

    boolean viewerCanUpdate();

    boolean viewerCanUpvote();

    List<GitHubCommentCannotUpdateReason> viewerCannotUpdateReasons();

    boolean viewerDidAuthor();

    boolean viewerHasUpvoted();
}
