package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAccessUserNamespaceRepositoryPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAccessUserNamespaceRepositoryPayloadSelectorImpl
        implements GitHubAccessUserNamespaceRepositoryPayloadSelector {

    private final Cursor cursor;

    GitHubAccessUserNamespaceRepositoryPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable Instant expiresAt() {
        return cursor.scalar("expiresAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }
}
