package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreateProjectV2StatusUpdatePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusUpdateSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreateProjectV2StatusUpdatePayloadSelectorImpl
        implements GitHubCreateProjectV2StatusUpdatePayloadSelector {

    private final Cursor cursor;

    GitHubCreateProjectV2StatusUpdatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R statusUpdate(
            final Function<GitHubProjectV2StatusUpdateSelector, R> selection) {
        return cursor.object(
                "statusUpdate", child -> selection.apply(new GitHubProjectV2StatusUpdateSelectorImpl(child)));
    }
}
