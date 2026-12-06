package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentAuthorAssociation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommentCannotUpdateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSeverity;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewSourceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentReactionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadSubjectType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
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
import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPullRequestReviewCommentSelectorImpl implements GitHubPullRequestReviewCommentSelector {

    private final Cursor cursor;

    GitHubPullRequestReviewCommentSelectorImpl(final Cursor cursor) {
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
    public @Nullable GitHubCopilotCodeReviewSeverity copilotCodeReviewSeverity() {
        return cursor.scalar(
                "copilotCodeReviewSeverity",
                LeafType.ofEnum(GitHubCopilotCodeReviewSeverity::of, GitHubCopilotCodeReviewSeverity.HIGH));
    }

    @Override
    public <R extends @Nullable Object> List<R> copilotCodeReviewSources(
            final Function<GitHubCopilotCodeReviewSourceSelector, R> selection) {
        return cursor.requiredList(
                "copilotCodeReviewSources",
                child -> selection.apply(new GitHubCopilotCodeReviewSourceSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public boolean createdViaEmail() {
        return cursor.requiredScalar("createdViaEmail", LeafType.BOOLEAN);
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public String diffHunk() {
        return cursor.requiredScalar("diffHunk", LeafType.STRING);
    }

    @Override
    public Instant draftedAt() {
        return cursor.requiredScalar("draftedAt", LeafType.INSTANT);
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
    public boolean isCopilotCodeReview() {
        return cursor.requiredScalar("isCopilotCodeReview", LeafType.BOOLEAN);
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
    public @Nullable Integer line() {
        return cursor.scalar("line", LeafType.INT);
    }

    @Override
    public @Nullable String minimizedReason() {
        return cursor.scalar("minimizedReason", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R originalCommit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("originalCommit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer originalLine() {
        return cursor.scalar("originalLine", LeafType.INT);
    }

    @Deprecated
    @Override
    public int originalPosition() {
        return cursor.requiredScalar("originalPosition", LeafType.INT);
    }

    @Override
    public @Nullable Integer originalStartLine() {
        return cursor.scalar("originalStartLine", LeafType.INT);
    }

    @Override
    public boolean outdated() {
        return cursor.requiredScalar("outdated", LeafType.BOOLEAN);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable Integer position() {
        return cursor.scalar("position", LeafType.INT);
    }

    @Override
    public @Nullable Instant publishedAt() {
        return cursor.scalar("publishedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R pullRequest(final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.requiredObject("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pullRequestReview(
            final Function<GitHubPullRequestReviewSelector, R> selection) {
        return cursor.object(
                "pullRequestReview", child -> selection.apply(new GitHubPullRequestReviewSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> reactionGroups(
            final Function<GitHubReactionGroupSelector, R> selection) {
        return cursor.list("reactionGroups", child -> selection.apply(new GitHubReactionGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reactions(
            final Paging paging,
            final GitHubPullRequestReviewCommentReactionsFilter filter,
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
                paging,
                GitHubPullRequestReviewCommentReactionsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R replyTo(
            final Function<GitHubPullRequestReviewCommentSelector, R> selection) {
        return cursor.object(
                "replyTo", child -> selection.apply(new GitHubPullRequestReviewCommentSelectorImpl(child)));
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
    public @Nullable Integer startLine() {
        return cursor.scalar("startLine", LeafType.INT);
    }

    @Override
    public GitHubPullRequestReviewCommentState state() {
        return cursor.requiredScalar(
                "state",
                LeafType.ofEnum(GitHubPullRequestReviewCommentState::of, GitHubPullRequestReviewCommentState.PENDING));
    }

    @Override
    public GitHubPullRequestReviewThreadSubjectType subjectType() {
        return cursor.requiredScalar(
                "subjectType",
                LeafType.ofEnum(
                        GitHubPullRequestReviewThreadSubjectType::of, GitHubPullRequestReviewThreadSubjectType.FILE));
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
