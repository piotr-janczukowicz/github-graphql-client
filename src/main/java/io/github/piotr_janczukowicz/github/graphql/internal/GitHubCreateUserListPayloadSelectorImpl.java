package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreateUserListPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserListSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreateUserListPayloadSelectorImpl implements GitHubCreateUserListPayloadSelector {

    private final Cursor cursor;

    GitHubCreateUserListPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R list(final Function<GitHubUserListSelector, R> selection) {
        return cursor.object("list", child -> selection.apply(new GitHubUserListSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R viewer(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("viewer", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
