package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubClearProjectV2ItemFieldValuePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubClearProjectV2ItemFieldValuePayloadSelectorImpl
        implements GitHubClearProjectV2ItemFieldValuePayloadSelector {

    private final Cursor cursor;

    GitHubClearProjectV2ItemFieldValuePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectV2Item(
            final Function<GitHubProjectV2ItemSelector, R> selection) {
        return cursor.object("projectV2Item", child -> selection.apply(new GitHubProjectV2ItemSelectorImpl(child)));
    }
}
