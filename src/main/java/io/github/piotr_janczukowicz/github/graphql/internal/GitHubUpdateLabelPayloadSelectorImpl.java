package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateLabelPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateLabelPayloadSelectorImpl implements GitHubUpdateLabelPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateLabelPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R label(final Function<GitHubLabelSelector, R> selection) {
        return cursor.object("label", child -> selection.apply(new GitHubLabelSelectorImpl(child)));
    }
}
