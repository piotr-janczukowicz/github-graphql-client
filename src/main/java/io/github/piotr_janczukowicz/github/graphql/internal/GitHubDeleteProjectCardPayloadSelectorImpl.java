package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeleteProjectCardPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitHubDeleteProjectCardPayloadSelectorImpl implements GitHubDeleteProjectCardPayloadSelector {

    private final Cursor cursor;

    GitHubDeleteProjectCardPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R column(final Function<GitHubProjectColumnSelector, R> selection) {
        return cursor.object("column", child -> selection.apply(new GitHubProjectColumnSelectorImpl(child)));
    }

    @Override
    public @Nullable String deletedCardId() {
        return cursor.scalar("deletedCardId", LeafType.STRING);
    }
}
