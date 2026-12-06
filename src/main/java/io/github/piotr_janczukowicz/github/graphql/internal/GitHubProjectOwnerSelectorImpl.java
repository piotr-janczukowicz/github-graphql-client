package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOwnerProjectsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOwnerProjectsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectOwnerSelectorImpl implements GitHubProjectOwnerSelector {

    private final Cursor cursor;

    GitHubProjectOwnerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated
    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R project(
            final int number, final Function<GitHubProjectSelector, R> selection) {
        return cursor.object(
                "project",
                child -> selection.apply(new GitHubProjectSelectorImpl(child)),
                Argument.of("number", "Int!", number));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging,
            final GitHubProjectOwnerProjectsFilter filter,
            final Function<GitHubProjectSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "projects",
                child -> selection.apply(new GitHubProjectSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "ProjectOrder", filter.orderBy(), GitHubProjectOrder::toVariable),
                Argument.of("search", "String", filter.search()),
                Argument.of("states", "[ProjectState!]", filter.states(), GitHubProjectState::value));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> projects(
            final Paging paging, final Function<GitHubProjectSelector, R> selection) {
        return projects(
                paging, GitHubProjectOwnerProjectsFilterBuilder.builder().build(), selection);
    }

    @Deprecated
    @Override
    public String projectsResourcePath() {
        return cursor.requiredScalar("projectsResourcePath", LeafType.STRING);
    }

    @Deprecated
    @Override
    public String projectsUrl() {
        return cursor.requiredScalar("projectsUrl", LeafType.STRING);
    }

    @Deprecated
    @Override
    public boolean viewerCanCreateProjects() {
        return cursor.requiredScalar("viewerCanCreateProjects", LeafType.BOOLEAN);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubProjectOwnerSelector.class, type, selection);
    }
}
