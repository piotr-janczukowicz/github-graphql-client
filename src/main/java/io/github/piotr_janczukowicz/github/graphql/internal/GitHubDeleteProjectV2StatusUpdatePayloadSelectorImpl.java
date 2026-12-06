package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeleteProjectV2StatusUpdatePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeleteProjectV2StatusUpdatePayloadSelectorImpl
        implements GitHubDeleteProjectV2StatusUpdatePayloadSelector {

    private final Cursor cursor;

    GitHubDeleteProjectV2StatusUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable String deletedStatusUpdateId() {
        return cursor.scalar("deletedStatusUpdateId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectV2(final Function<GitHubProjectV2Selector, R> selection) {
        return cursor.object("projectV2", child -> selection.apply(new GitHubProjectV2SelectorImpl(child)));
    }
}
