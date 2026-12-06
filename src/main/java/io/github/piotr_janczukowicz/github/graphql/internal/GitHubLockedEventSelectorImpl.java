package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockedEventSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubLockedEventSelectorImpl implements GitHubLockedEventSelector {

    private final Cursor cursor;

    GitHubLockedEventSelectorImpl(final Cursor cursor) {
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
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubLockReason lockReason() {
        return cursor.scalar("lockReason", LeafType.ofEnum(GitHubLockReason::of, GitHubLockReason.OFF_TOPIC));
    }

    @Override
    public <R extends @Nullable Object> R lockable(final Function<GitHubLockableSelector, R> selection) {
        return cursor.requiredObject("lockable", child -> selection.apply(new GitHubLockableSelectorImpl(child)));
    }
}
