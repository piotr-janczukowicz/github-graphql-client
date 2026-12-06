package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateUserListsForItemPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserListItemsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserListSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateUserListsForItemPayloadSelectorImpl implements GitHubUpdateUserListsForItemPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateUserListsForItemPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R item(final Function<GitHubUserListItemsSelector, R> selection) {
        return cursor.object("item", child -> selection.apply(new GitHubUserListItemsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> lists(final Function<GitHubUserListSelector, R> selection) {
        return cursor.list("lists", child -> selection.apply(new GitHubUserListSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
