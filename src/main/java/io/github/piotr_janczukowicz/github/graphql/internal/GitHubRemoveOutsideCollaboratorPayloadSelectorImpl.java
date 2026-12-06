package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRemoveOutsideCollaboratorPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRemoveOutsideCollaboratorPayloadSelectorImpl
        implements GitHubRemoveOutsideCollaboratorPayloadSelector {

    private final Cursor cursor;

    GitHubRemoveOutsideCollaboratorPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R removedUser(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("removedUser", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }
}
