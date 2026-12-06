package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDiscussionSelector {

    @Nullable GitHubLockReason activeLockReason();

    <R extends @Nullable Object> @Nullable R answer(Function<GitHubDiscussionCommentSelector, R> selection);

    @Nullable Instant answerChosenAt();

    <R extends @Nullable Object> @Nullable R answerChosenBy(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> @Nullable R author(Function<GitHubActorSelector, R> selection);

    GitHubCommentAuthorAssociation authorAssociation();

    String body();

    String bodyHTML();

    String bodyText();

    <R extends @Nullable Object> R category(Function<GitHubDiscussionCategorySelector, R> selection);

    boolean closed();

    @Nullable Instant closedAt();

    <R extends @Nullable Object> Connection<R> comments(
            Paging paging, Function<GitHubDiscussionCommentSelector, R> selection);

    Instant createdAt();

    boolean createdViaEmail();

    @Nullable Integer databaseId();

    <R extends @Nullable Object> @Nullable R editor(Function<GitHubActorSelector, R> selection);

    String id();

    boolean includesCreatedEdit();

    @Nullable Boolean isAnswered();

    <R extends @Nullable Object> Connection<R> labels(
            Paging paging, GitHubDiscussionLabelsFilter filter, Function<GitHubLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitHubLabelSelector, R> selection);

    @Nullable Instant lastEditedAt();

    boolean locked();

    int number();

    <R extends @Nullable Object> @Nullable R poll(Function<GitHubDiscussionPollSelector, R> selection);

    @Nullable Instant publishedAt();

    <R extends @Nullable Object> List<R> reactionGroups(Function<GitHubReactionGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(
            Paging paging, GitHubDiscussionReactionsFilter filter, Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(Paging paging, Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    @Nullable GitHubDiscussionStateReason stateReason();

    String title();

    Instant updatedAt();

    int upvoteCount();

    String url();

    <R extends @Nullable Object> Connection<R> userContentEdits(
            Paging paging, Function<GitHubUserContentEditSelector, R> selection);

    boolean viewerCanClose();

    boolean viewerCanDelete();

    boolean viewerCanLabel();

    boolean viewerCanReact();

    boolean viewerCanReopen();

    boolean viewerCanSubscribe();

    boolean viewerCanUpdate();

    boolean viewerCanUpvote();

    boolean viewerDidAuthor();

    boolean viewerHasUpvoted();

    @Nullable GitHubSubscriptionState viewerSubscription();
}
