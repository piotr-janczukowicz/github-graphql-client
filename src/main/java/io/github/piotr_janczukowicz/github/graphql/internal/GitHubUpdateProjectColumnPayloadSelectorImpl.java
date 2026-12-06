package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateProjectColumnPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitHubUpdateProjectColumnPayloadSelectorImpl implements GitHubUpdateProjectColumnPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateProjectColumnPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectColumn(
            final Function<GitHubProjectColumnSelector, R> selection) {
        return cursor.object("projectColumn", child -> selection.apply(new GitHubProjectColumnSelectorImpl(child)));
    }
}
