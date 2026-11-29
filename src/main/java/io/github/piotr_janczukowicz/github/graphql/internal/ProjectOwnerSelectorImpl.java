package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.Page;
import io.github.piotr_janczukowicz.github.graphql.Paging;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectOwnerProjectsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectOwnerProjectsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectSelector;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class ProjectOwnerSelectorImpl implements ProjectOwnerSelector {

    private final Cursor cursor;

    ProjectOwnerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated
    @Override
    public String id() {
        return cursor.getRequired("id", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public <R> @Nullable R project(final int number, final Function<ProjectSelector, R> selection) {
        return cursor.object(
                "project",
                child -> selection.apply(new ProjectSelectorImpl(child)),
                Argument.of("number", "Int!", number));
    }

    @Deprecated
    @Override
    public <R> Page<R> projects(
            final Paging paging,
            final ProjectOwnerProjectsFilter arguments,
            final Function<ProjectSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(arguments, "arguments");
        return cursor.pageRequired(
                "projects",
                child -> selection.apply(new ProjectSelectorImpl(child)),
                Argument.of("first", "Int!", paging.first()),
                Argument.of("after", "String", paging.after()),
                Argument.of(
                        "orderBy",
                        "ProjectOrder",
                        arguments.orderBy() == null ? null : arguments.orderBy().toVariable()),
                Argument.of("search", "String", arguments.search()),
                Argument.of("states", "[ProjectState!]", arguments.states()));
    }

    @Deprecated
    @Override
    public <R> Page<R> projects(final Paging paging, final Function<ProjectSelector, R> selection) {
        return projects(paging, ProjectOwnerProjectsFilterBuilder.builder().build(), selection);
    }

    @Deprecated
    @Override
    public String projectsResourcePath() {
        return cursor.getRequired("projectsResourcePath", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public String projectsUrl() {
        return cursor.getRequired("projectsUrl", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public boolean viewerCanCreateProjects() {
        return cursor.getRequired("viewerCanCreateProjects", ScalarType.BOOLEAN);
    }

    @Override
    public <S, R> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Branches.on(cursor, ProjectOwnerSelector.class, type, selection);
    }
}
