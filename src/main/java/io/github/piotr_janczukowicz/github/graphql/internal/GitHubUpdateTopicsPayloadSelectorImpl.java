package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateTopicsPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateTopicsPayloadSelectorImpl implements GitHubUpdateTopicsPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateTopicsPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> invalidTopicNames() {
        return cursor.scalarList("invalidTopicNames", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }
}
