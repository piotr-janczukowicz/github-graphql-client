package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckConclusionState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckStatusState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckStepSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

final class GitHubCheckStepSelectorImpl implements GitHubCheckStepSelector {

    private final Cursor cursor;

    GitHubCheckStepSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Instant completedAt() {
        return cursor.scalar("completedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable GitHubCheckConclusionState conclusion() {
        return cursor.scalar(
                "conclusion",
                LeafType.ofEnum(GitHubCheckConclusionState::of, GitHubCheckConclusionState.ACTION_REQUIRED));
    }

    @Override
    public @Nullable String externalId() {
        return cursor.scalar("externalId", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public int number() {
        return cursor.requiredScalar("number", LeafType.INT);
    }

    @Override
    public @Nullable Integer secondsToCompletion() {
        return cursor.scalar("secondsToCompletion", LeafType.INT);
    }

    @Override
    public @Nullable Instant startedAt() {
        return cursor.scalar("startedAt", LeafType.INSTANT);
    }

    @Override
    public GitHubCheckStatusState status() {
        return cursor.requiredScalar(
                "status", LeafType.ofEnum(GitHubCheckStatusState::of, GitHubCheckStatusState.COMPLETED));
    }
}
