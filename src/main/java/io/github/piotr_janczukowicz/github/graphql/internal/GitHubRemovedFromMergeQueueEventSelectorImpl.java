package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRemovedFromMergeQueueEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRemovedFromMergeQueueEventSelectorImpl implements GitHubRemovedFromMergeQueueEventSelector {

    private final Cursor cursor;

    GitHubRemovedFromMergeQueueEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R beforeCommit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("beforeCommit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R enqueuer(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("enqueuer", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeQueue(final Function<GitHubMergeQueueSelector, R> selection) {
        return cursor.object("mergeQueue", child -> selection.apply(new GitHubMergeQueueSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pullRequest(
            final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.object("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }

    @Override
    public @Nullable String reason() {
        return cursor.scalar("reason", LeafType.STRING);
    }
}
