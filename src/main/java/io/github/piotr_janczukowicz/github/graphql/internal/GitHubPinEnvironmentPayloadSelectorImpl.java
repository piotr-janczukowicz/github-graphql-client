package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnvironmentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinEnvironmentPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedEnvironmentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPinEnvironmentPayloadSelectorImpl implements GitHubPinEnvironmentPayloadSelector {

    private final Cursor cursor;

    GitHubPinEnvironmentPayloadSelectorImpl(final Cursor cursor) {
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

    @Override
    public <R extends @Nullable Object> @Nullable R pinnedEnvironment(
            final Function<GitHubPinnedEnvironmentSelector, R> selection) {
        return cursor.object(
                "pinnedEnvironment", child -> selection.apply(new GitHubPinnedEnvironmentSelectorImpl(child)));
    }
}
