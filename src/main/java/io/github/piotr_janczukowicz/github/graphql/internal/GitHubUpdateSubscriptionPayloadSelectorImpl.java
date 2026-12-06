package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSubscribableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateSubscriptionPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateSubscriptionPayloadSelectorImpl implements GitHubUpdateSubscriptionPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateSubscriptionPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R subscribable(
            final Function<GitHubSubscribableSelector, R> selection) {
        return cursor.object("subscribable", child -> selection.apply(new GitHubSubscribableSelectorImpl(child)));
    }
}
