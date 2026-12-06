package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactableReactionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactableReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubReactableSelectorImpl implements GitHubReactableSelector {

    private final Cursor cursor;

    GitHubReactableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> reactionGroups(
            final Function<GitHubReactionGroupSelector, R> selection) {
        return cursor.list("reactionGroups", child -> selection.apply(new GitHubReactionGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reactions(
            final Paging paging,
            final GitHubReactableReactionsFilter filter,
            final Function<GitHubReactionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "reactions",
                child -> selection.apply(new GitHubReactionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("content", "ReactionContent", filter.content(), GitHubReactionContent::value),
                Argument.of("orderBy", "ReactionOrder", filter.orderBy(), GitHubReactionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reactions(
            final Paging paging, final Function<GitHubReactionSelector, R> selection) {
        return reactions(paging, GitHubReactableReactionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean viewerCanReact() {
        return cursor.requiredScalar("viewerCanReact", LeafType.BOOLEAN);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubReactableSelector.class, type, selection);
    }
}
