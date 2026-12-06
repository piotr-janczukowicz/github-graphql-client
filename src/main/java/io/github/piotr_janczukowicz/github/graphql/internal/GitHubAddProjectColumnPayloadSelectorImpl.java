package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddProjectColumnPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitHubAddProjectColumnPayloadSelectorImpl implements GitHubAddProjectColumnPayloadSelector {

    private final Cursor cursor;

    GitHubAddProjectColumnPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R columnEdge(
            final Function<GitHubProjectColumnEdgeSelector, R> selection) {
        return cursor.object("columnEdge", child -> selection.apply(new GitHubProjectColumnEdgeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitHubProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitHubProjectSelectorImpl(child)));
    }
}
