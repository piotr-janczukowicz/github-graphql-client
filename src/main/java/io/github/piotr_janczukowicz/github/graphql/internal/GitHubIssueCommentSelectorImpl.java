package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentCannotUpdateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentReactionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserContentEditSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIssueCommentSelectorImpl implements GitHubIssueCommentSelector {

    private final Cursor cursor;

    GitHubIssueCommentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public GitHubCommentAuthorAssociation authorAssociation() {
        return cursor.requiredScalar(
                "authorAssociation",
                LeafType.ofEnum(GitHubCommentAuthorAssociation::of, GitHubCommentAuthorAssociation.COLLABORATOR));
    }

    @Override
    public String body() {
        return cursor.requiredScalar("body", LeafType.STRING);
    }

    @Override
    public String bodyHTML() {
        return cursor.requiredScalar("bodyHTML", LeafType.STRING);
    }

    @Override
    public String bodyText() {
        return cursor.requiredScalar("bodyText", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public boolean createdViaEmail() {
        return cursor.requiredScalar("createdViaEmail", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R editor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("editor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.scalar("fullDatabaseId", LeafType.BIG_INTEGER);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean includesCreatedEdit() {
        return cursor.requiredScalar("includesCreatedEdit", LeafType.BOOLEAN);
    }

    @Override
    public boolean isMinimized() {
        return cursor.requiredScalar("isMinimized", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean isPinned() {
        return cursor.scalar("isPinned", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R issue(final Function<GitHubIssueSelector, R> selection) {
        return cursor.requiredObject("issue", child -> selection.apply(new GitHubIssueSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant lastEditedAt() {
        return cursor.scalar("lastEditedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String minimizedReason() {
        return cursor.scalar("minimizedReason", LeafType.STRING);
    }

    @Override
    public @Nullable Instant pinnedAt() {
        return cursor.scalar("pinnedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pinnedBy(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("pinnedBy", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant publishedAt() {
        return cursor.scalar("publishedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pullRequest(
            final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.object("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> reactionGroups(
            final Function<GitHubReactionGroupSelector, R> selection) {
        return cursor.list("reactionGroups", child -> selection.apply(new GitHubReactionGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reactions(
            final Paging paging,
            final GitHubIssueCommentReactionsFilter filter,
            final Function<GitHubReactionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "reactions",
                child -> selection.apply(new GitHubReactionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("content", "ReactionContent", filter.content(), GitHubReactionContent::value),
                Argument.of("orderBy", "ReactionOrder", filter.orderBy(), GitHubReactionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reactions(
            final Paging paging, final Function<GitHubReactionSelector, R> selection) {
        return reactions(
                paging, GitHubIssueCommentReactionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> userContentEdits(
            final Paging paging, final Function<GitHubUserContentEditSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "userContentEdits",
                child -> selection.apply(new GitHubUserContentEditSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public boolean viewerCanDelete() {
        return cursor.requiredScalar("viewerCanDelete", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanMinimize() {
        return cursor.requiredScalar("viewerCanMinimize", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanPin() {
        return cursor.requiredScalar("viewerCanPin", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanReact() {
        return cursor.requiredScalar("viewerCanReact", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUnminimize() {
        return cursor.requiredScalar("viewerCanUnminimize", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUnpin() {
        return cursor.requiredScalar("viewerCanUnpin", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUpdate() {
        return cursor.requiredScalar("viewerCanUpdate", LeafType.BOOLEAN);
    }

    @Override
    public List<GitHubCommentCannotUpdateReason> viewerCannotUpdateReasons() {
        return cursor.requiredScalarList(
                "viewerCannotUpdateReasons",
                LeafType.ofEnum(GitHubCommentCannotUpdateReason::of, GitHubCommentCannotUpdateReason.ARCHIVED));
    }

    @Override
    public boolean viewerDidAuthor() {
        return cursor.requiredScalar("viewerDidAuthor", LeafType.BOOLEAN);
    }
}
