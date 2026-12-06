package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddAssigneesToAssignablePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAssignableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAddAssigneesToAssignablePayloadSelectorImpl implements GitHubAddAssigneesToAssignablePayloadSelector {

    private final Cursor cursor;

    GitHubAddAssigneesToAssignablePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R assignable(final Function<GitHubAssignableSelector, R> selection) {
        return cursor.object("assignable", child -> selection.apply(new GitHubAssignableSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }
}
