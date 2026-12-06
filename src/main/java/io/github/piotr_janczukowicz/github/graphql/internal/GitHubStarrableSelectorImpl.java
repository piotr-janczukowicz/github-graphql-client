package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarrableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarrableStargazersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarrableStargazersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubStarrableSelectorImpl implements GitHubStarrableSelector {

    private final Cursor cursor;

    GitHubStarrableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public int stargazerCount() {
        return cursor.requiredScalar("stargazerCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> stargazers(
            final Paging paging,
            final GitHubStarrableStargazersFilter filter,
            final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "stargazers",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "StarOrder", filter.orderBy(), GitHubStarOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> stargazers(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        return stargazers(
                paging, GitHubStarrableStargazersFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean viewerHasStarred() {
        return cursor.requiredScalar("viewerHasStarred", LeafType.BOOLEAN);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubStarrableSelector.class, type, selection);
    }
}
