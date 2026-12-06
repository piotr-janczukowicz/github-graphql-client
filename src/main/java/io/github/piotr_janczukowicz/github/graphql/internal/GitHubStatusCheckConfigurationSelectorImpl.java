package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusCheckConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubStatusCheckConfigurationSelectorImpl implements GitHubStatusCheckConfigurationSelector {

    private final Cursor cursor;

    GitHubStatusCheckConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String context() {
        return cursor.requiredScalar("context", LeafType.STRING);
    }

    @Override
    public @Nullable Integer integrationId() {
        return cursor.scalar("integrationId", LeafType.INT);
    }
}
