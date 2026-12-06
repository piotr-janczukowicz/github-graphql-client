package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueEntryState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubMergeQueueEntrySelectorImpl implements GitHubMergeQueueEntrySelector {

    private final Cursor cursor;

    GitHubMergeQueueEntrySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R baseCommit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("baseCommit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public Instant enqueuedAt() {
        return cursor.requiredScalar("enqueuedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R enqueuer(final Function<GitHubActorSelector, R> selection) {
        return cursor.requiredObject("enqueuer", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer estimatedTimeToMerge() {
        return cursor.scalar("estimatedTimeToMerge", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R headCommit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("headCommit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean jump() {
        return cursor.requiredScalar("jump", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeQueue(final Function<GitHubMergeQueueSelector, R> selection) {
        return cursor.object("mergeQueue", child -> selection.apply(new GitHubMergeQueueSelectorImpl(child)));
    }

    @Override
    public int position() {
        return cursor.requiredScalar("position", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pullRequest(
            final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.object("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }

    @Override
    public boolean solo() {
        return cursor.requiredScalar("solo", LeafType.BOOLEAN);
    }

    @Override
    public GitHubMergeQueueEntryState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitHubMergeQueueEntryState::of, GitHubMergeQueueEntryState.AWAITING_CHECKS));
    }
}
