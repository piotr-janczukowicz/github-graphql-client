package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewDismissedEventSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubReviewDismissedEventSelectorImpl implements GitHubReviewDismissedEventSelector {

    private final Cursor cursor;

    GitHubReviewDismissedEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public @Nullable String dismissalMessage() {
        return cursor.scalar("dismissalMessage", LeafType.STRING);
    }

    @Override
    public @Nullable String dismissalMessageHTML() {
        return cursor.scalar("dismissalMessageHTML", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitHubPullRequestReviewState previousReviewState() {
        return cursor.requiredScalar(
                "previousReviewState",
                LeafType.ofEnum(GitHubPullRequestReviewState::of, GitHubPullRequestReviewState.APPROVED));
    }

    @Override
    public <R extends @Nullable Object> R pullRequest(final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.requiredObject("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pullRequestCommit(
            final Function<GitHubPullRequestCommitSelector, R> selection) {
        return cursor.object(
                "pullRequestCommit", child -> selection.apply(new GitHubPullRequestCommitSelectorImpl(child)));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R review(
            final Function<GitHubPullRequestReviewSelector, R> selection) {
        return cursor.object("review", child -> selection.apply(new GitHubPullRequestReviewSelectorImpl(child)));
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
