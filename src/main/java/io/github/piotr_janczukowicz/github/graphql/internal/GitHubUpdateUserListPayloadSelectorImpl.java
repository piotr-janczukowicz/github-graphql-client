package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateUserListPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserListSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateUserListPayloadSelectorImpl implements GitHubUpdateUserListPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateUserListPayloadSelectorImpl(final Cursor cursor) {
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
}
