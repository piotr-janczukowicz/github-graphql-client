package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeleteProjectV2ViewPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeleteProjectV2ViewPayloadSelectorImpl implements GitHubDeleteProjectV2ViewPayloadSelector {

    private final Cursor cursor;

    GitHubDeleteProjectV2ViewPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectV2View(
            final Function<GitHubProjectV2ViewSelector, R> selection) {
        return cursor.object("projectV2View", child -> selection.apply(new GitHubProjectV2ViewSelectorImpl(child)));
    }
}
