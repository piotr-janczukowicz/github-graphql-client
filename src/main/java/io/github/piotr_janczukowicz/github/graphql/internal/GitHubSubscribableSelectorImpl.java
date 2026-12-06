package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscribableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscriptionState;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSubscribableSelectorImpl implements GitHubSubscribableSelector {

    private final Cursor cursor;

    GitHubSubscribableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean viewerCanSubscribe() {
        return cursor.requiredScalar("viewerCanSubscribe", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitHubSubscriptionState viewerSubscription() {
        return cursor.scalar(
                "viewerSubscription", LeafType.ofEnum(GitHubSubscriptionState::of, GitHubSubscriptionState.IGNORED));
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubSubscribableSelector.class, type, selection);
    }
}
