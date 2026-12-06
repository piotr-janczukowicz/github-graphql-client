package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubLockableSelectorImpl implements GitHubLockableSelector {

    private final Cursor cursor;

    GitHubLockableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitHubLockReason activeLockReason() {
        return cursor.scalar("activeLockReason", LeafType.ofEnum(GitHubLockReason::of, GitHubLockReason.OFF_TOPIC));
    }

    @Override
    public boolean locked() {
        return cursor.requiredScalar("locked", LeafType.BOOLEAN);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubLockableSelector.class, type, selection);
    }
}
