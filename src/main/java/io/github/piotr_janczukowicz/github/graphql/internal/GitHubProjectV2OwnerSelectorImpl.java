package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Order;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OwnerProjectsV2Filter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OwnerProjectsV2FilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2OwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2PermissionLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2OwnerSelectorImpl implements GitHubProjectV2OwnerSelector {

    private final Cursor cursor;

    GitHubProjectV2OwnerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectV2(
            final int number, final Function<GitHubProjectV2Selector, R> selection) {
        return cursor.object(
                "projectV2",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of("number", "Int!", number));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectsV2(
            final Paging paging,
            final GitHubProjectV2OwnerProjectsV2Filter filter,
            final Function<GitHubProjectV2Selector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "projectsV2",
                child -> selection.apply(new GitHubProjectV2SelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "minPermissionLevel",
                        "ProjectV2PermissionLevel",
                        filter.minPermissionLevel(),
                        GitHubProjectV2PermissionLevel::value),
                Argument.of("orderBy", "ProjectV2Order", filter.orderBy(), GitHubProjectV2Order::toVariable),
                Argument.of("query", "String", filter.query()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> projectsV2(
            final Paging paging, final Function<GitHubProjectV2Selector, R> selection) {
        return projectsV2(
                paging, GitHubProjectV2OwnerProjectsV2FilterBuilder.builder().build(), selection);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubProjectV2OwnerSelector.class, type, selection);
    }
}
