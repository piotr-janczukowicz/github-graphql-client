package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiffSide;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadCommentsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadCommentsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadResolutionReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadSubjectType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPullRequestReviewThreadSelectorImpl implements GitHubPullRequestReviewThreadSelector {

    private final Cursor cursor;

    GitHubPullRequestReviewThreadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> comments(
            final Paging paging,
            final GitHubPullRequestReviewThreadCommentsFilter filter,
            final Function<GitHubPullRequestReviewCommentSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "comments",
                child -> selection.apply(new GitHubPullRequestReviewCommentSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("skip", "Int", filter.skip()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> comments(
            final Paging paging, final Function<GitHubPullRequestReviewCommentSelector, R> selection) {
        return comments(
                paging,
                GitHubPullRequestReviewThreadCommentsFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public GitHubDiffSide diffSide() {
        return cursor.requiredScalar("diffSide", LeafType.ofEnum(GitHubDiffSide::of, GitHubDiffSide.LEFT));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isCollapsed() {
        return cursor.requiredScalar("isCollapsed", LeafType.BOOLEAN);
    }

    @Override
    public boolean isOutdated() {
        return cursor.requiredScalar("isOutdated", LeafType.BOOLEAN);
    }

    @Override
    public boolean isResolved() {
        return cursor.requiredScalar("isResolved", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Integer line() {
        return cursor.scalar("line", LeafType.INT);
    }

    @Override
    public @Nullable Integer originalLine() {
        return cursor.scalar("originalLine", LeafType.INT);
    }

    @Override
    public @Nullable Integer originalStartLine() {
        return cursor.scalar("originalStartLine", LeafType.INT);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R pullRequest(final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.requiredObject("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public @Nullable GitHubPullRequestReviewThreadResolutionReason resolutionReason() {
        return cursor.scalar(
                "resolutionReason",
                LeafType.ofEnum(
                        GitHubPullRequestReviewThreadResolutionReason::of,
                        GitHubPullRequestReviewThreadResolutionReason.ADDRESSED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R resolvedBy(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("resolvedBy", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public @Nullable GitHubDiffSide startDiffSide() {
        return cursor.scalar("startDiffSide", LeafType.ofEnum(GitHubDiffSide::of, GitHubDiffSide.LEFT));
    }

    @Override
    public @Nullable Integer startLine() {
        return cursor.scalar("startLine", LeafType.INT);
    }

    @Override
    public GitHubPullRequestReviewThreadSubjectType subjectType() {
        return cursor.requiredScalar(
                "subjectType",
                LeafType.ofEnum(
                        GitHubPullRequestReviewThreadSubjectType::of, GitHubPullRequestReviewThreadSubjectType.FILE));
    }

    @Override
    public boolean viewerCanReply() {
        return cursor.requiredScalar("viewerCanReply", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanResolve() {
        return cursor.requiredScalar("viewerCanResolve", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUnresolve() {
        return cursor.requiredScalar("viewerCanUnresolve", LeafType.BOOLEAN);
    }
}
