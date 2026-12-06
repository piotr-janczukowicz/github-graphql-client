package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubChangeUserStatusPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubChangeUserStatusPayloadSelectorImpl implements GitHubChangeUserStatusPayloadSelector {

    private final Cursor cursor;

    GitHubChangeUserStatusPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R status(final Function<GitHubUserStatusSelector, R> selection) {
        return cursor.object("status", child -> selection.apply(new GitHubUserStatusSelectorImpl(child)));
    }
}
