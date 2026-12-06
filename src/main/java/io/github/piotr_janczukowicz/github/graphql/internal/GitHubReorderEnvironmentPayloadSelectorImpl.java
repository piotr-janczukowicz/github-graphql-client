package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReorderEnvironmentPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubReorderEnvironmentPayloadSelectorImpl implements GitHubReorderEnvironmentPayloadSelector {

    private final Cursor cursor;

    GitHubReorderEnvironmentPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R environment(
            final Function<GitHubEnvironmentSelector, R> selection) {
        return cursor.object("environment", child -> selection.apply(new GitHubEnvironmentSelectorImpl(child)));
    }
}
