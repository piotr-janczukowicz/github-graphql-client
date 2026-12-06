package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateProjectV2ItemFieldValuePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateProjectV2ItemFieldValuePayloadSelectorImpl
        implements GitHubUpdateProjectV2ItemFieldValuePayloadSelector {

    private final Cursor cursor;

    GitHubUpdateProjectV2ItemFieldValuePayloadSelectorImpl(final Cursor cursor) {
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
