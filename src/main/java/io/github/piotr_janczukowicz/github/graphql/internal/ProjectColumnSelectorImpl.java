package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.Page;
import io.github.piotr_janczukowicz.github.graphql.Paging;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectColumnCardsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectColumnCardsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectColumnPurpose;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectColumnSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectSelector;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class ProjectColumnSelectorImpl implements ProjectColumnSelector {

    private final Cursor cursor;

    ProjectColumnSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated
    @Override
    public <R> Page<R> cards(
            final Paging paging,
            final ProjectColumnCardsFilter arguments,
            final Function<ProjectCardSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(arguments, "arguments");
        return cursor.pageRequired(
                "cards",
                child -> selection.apply(new ProjectCardSelectorImpl(child)),
                Argument.of("first", "Int!", paging.first()),
                Argument.of("after", "String", paging.after()),
                Argument.of("archivedStates", "[ProjectCardArchivedState]", arguments.archivedStates()));
    }

    @Deprecated
    @Override
    public <R> Page<R> cards(final Paging paging, final Function<ProjectCardSelector, R> selection) {
        return cards(paging, ProjectColumnCardsFilterBuilder.builder().build(), selection);
    }

    @Deprecated
    @Override
    public Instant createdAt() {
        return cursor.getRequired("createdAt", ScalarType.INSTANT);
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.get("databaseId", ScalarType.INT);
    }

    @Deprecated
    @Override
    public String id() {
        return cursor.getRequired("id", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public String name() {
        return cursor.getRequired("name", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public <R> R project(final Function<ProjectSelector, R> selection) {
        return cursor.objectRequired("project", child -> selection.apply(new ProjectSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable ProjectColumnPurpose purpose() {
        return cursor.get("purpose", ScalarType.enumeration(ProjectColumnPurpose::of, ProjectColumnPurpose.DONE));
    }

    @Deprecated
    @Override
    public String resourcePath() {
        return cursor.getRequired("resourcePath", ScalarType.STRING);
    }

    @Deprecated
    @Override
    public Instant updatedAt() {
        return cursor.getRequired("updatedAt", ScalarType.INSTANT);
    }

    @Deprecated
    @Override
    public String url() {
        return cursor.getRequired("url", ScalarType.STRING);
    }
}
