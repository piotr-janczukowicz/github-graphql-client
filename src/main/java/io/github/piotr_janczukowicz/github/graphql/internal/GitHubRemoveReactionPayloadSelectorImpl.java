package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRemoveReactionPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRemoveReactionPayloadSelectorImpl implements GitHubRemoveReactionPayloadSelector {

    private final Cursor cursor;

    GitHubRemoveReactionPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R reaction(final Function<GitHubReactionSelector, R> selection) {
        return cursor.object("reaction", child -> selection.apply(new GitHubReactionSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> reactionGroups(
            final Function<GitHubReactionGroupSelector, R> selection) {
        return cursor.list("reactionGroups", child -> selection.apply(new GitHubReactionGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R subject(final Function<GitHubReactableSelector, R> selection) {
        return cursor.object("subject", child -> selection.apply(new GitHubReactableSelectorImpl(child)));
    }
}
