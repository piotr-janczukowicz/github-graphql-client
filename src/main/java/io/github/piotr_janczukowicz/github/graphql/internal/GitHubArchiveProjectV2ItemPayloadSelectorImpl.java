package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubArchiveProjectV2ItemPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubArchiveProjectV2ItemPayloadSelectorImpl implements GitHubArchiveProjectV2ItemPayloadSelector {

    private final Cursor cursor;

    GitHubArchiveProjectV2ItemPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R item(final Function<GitHubProjectV2ItemSelector, R> selection) {
        return cursor.object("item", child -> selection.apply(new GitHubProjectV2ItemSelectorImpl(child)));
    }
}
