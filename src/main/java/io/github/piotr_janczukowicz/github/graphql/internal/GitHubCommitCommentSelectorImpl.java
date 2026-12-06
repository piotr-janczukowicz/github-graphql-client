package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentCannotUpdateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentReactionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserContentEditSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCommitCommentSelectorImpl implements GitHubCommitCommentSelector {

    private final Cursor cursor;

    GitHubCommitCommentSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R commit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("commit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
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
    public @Nullable Instant lastEditedAt() {
        return cursor.scalar("lastEditedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String minimizedReason() {
        return cursor.scalar("minimizedReason", LeafType.STRING);
    }

    @Override
    public @Nullable String path() {
        return cursor.scalar("path", LeafType.STRING);
    }

    @Override
    public @Nullable Integer position() {
        return cursor.scalar("position", LeafType.INT);
    }

    @Override
    public @Nullable Instant publishedAt() {
        return cursor.scalar("publishedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> reactionGroups(
            final Function<GitHubReactionGroupSelector, R> selection) {
        return cursor.list("reactionGroups", child -> selection.apply(new GitHubReactionGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reactions(
            final Paging paging,
            final GitHubCommitCommentReactionsFilter filter,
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
                paging, GitHubCommitCommentReactionsFilterBuilder.builder().build(), selection);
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
    public boolean viewerCanReact() {
        return cursor.requiredScalar("viewerCanReact", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUnminimize() {
        return cursor.requiredScalar("viewerCanUnminimize", LeafType.BOOLEAN);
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
