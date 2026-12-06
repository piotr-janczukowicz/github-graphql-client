package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubLinkProjectV2ToRepositoryPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubLinkProjectV2ToRepositoryPayloadSelectorImpl
        implements GitHubLinkProjectV2ToRepositoryPayloadSelector {

    private final Cursor cursor;

    GitHubLinkProjectV2ToRepositoryPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }
}
