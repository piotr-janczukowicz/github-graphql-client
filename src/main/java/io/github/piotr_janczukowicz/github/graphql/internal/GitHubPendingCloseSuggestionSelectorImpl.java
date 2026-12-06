package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPendingCloseSuggestionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPendingCloseSuggestionSelectorImpl implements GitHubPendingCloseSuggestionSelector {

    private final Cursor cursor;

    GitHubPendingCloseSuggestionSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R duplicateOf(
            final Function<GitHubIssueOrPullRequestSelector, R> selection) {
        return cursor.object("duplicateOf", child -> selection.apply(new GitHubIssueOrPullRequestSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String rationale() {
        return cursor.scalar("rationale", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubIssueStateReason stateReason() {
        return cursor.scalar(
                "stateReason", LeafType.ofEnum(GitHubIssueStateReason::of, GitHubIssueStateReason.COMPLETED));
    }

    @Override
    public @Nullable Instant updatedAt() {
        return cursor.scalar("updatedAt", LeafType.INSTANT);
    }
}
