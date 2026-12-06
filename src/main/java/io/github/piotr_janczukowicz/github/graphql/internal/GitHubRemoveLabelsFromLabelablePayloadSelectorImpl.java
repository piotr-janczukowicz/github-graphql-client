package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRemoveLabelsFromLabelablePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRemoveLabelsFromLabelablePayloadSelectorImpl
        implements GitHubRemoveLabelsFromLabelablePayloadSelector {

    private final Cursor cursor;

    GitHubRemoveLabelsFromLabelablePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R labelable(final Function<GitHubLabelableSelector, R> selection) {
        return cursor.object("labelable", child -> selection.apply(new GitHubLabelableSelectorImpl(child)));
    }
}
