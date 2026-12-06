package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnlockLockablePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUnlockLockablePayloadSelectorImpl implements GitHubUnlockLockablePayloadSelector {

    private final Cursor cursor;

    GitHubUnlockLockablePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R unlockedRecord(
            final Function<GitHubLockableSelector, R> selection) {
        return cursor.object("unlockedRecord", child -> selection.apply(new GitHubLockableSelectorImpl(child)));
    }
}
