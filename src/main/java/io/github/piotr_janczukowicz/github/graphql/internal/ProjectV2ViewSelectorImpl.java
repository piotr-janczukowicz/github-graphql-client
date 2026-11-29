package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.Page;
import io.github.piotr_janczukowicz.github.graphql.Paging;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2FieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2SortByFieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2SortBySelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewGroupByFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewGroupByFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewGroupByFilter;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewGroupByFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewLayout;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewVerticalGroupByFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewVerticalGroupByFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewVerticalGroupByFilter;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewVerticalGroupByFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewVisibleFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.ProjectV2ViewVisibleFieldsFilterBuilder;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class ProjectV2ViewSelectorImpl implements ProjectV2ViewSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_PROJECT_V_2_FIELD_ORDER = "ProjectV2FieldOrder";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_ARGUMENTS = "arguments";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String ORDER_BY = "orderBy";

    private final Cursor cursor;

    ProjectV2ViewSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R> R configuration(final Function<ProjectV2ViewConfigurationSelector, R> selection) {
        return cursor.objectRequired(
                "configuration", child -> selection.apply(new ProjectV2ViewConfigurationSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.getRequired("createdAt", ScalarType.INSTANT);
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.get("databaseId", ScalarType.INT);
    }

    @Override
    public <R> Page<R> fields(
            final Paging paging,
            final ProjectV2ViewFieldsFilter arguments,
            final Function<ProjectV2FieldConfigurationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(arguments, PARAM_ARGUMENTS);
        return cursor.page(
                "fields",
                child -> selection.apply(new ProjectV2FieldConfigurationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.first()),
                Argument.of(AFTER, TYPE_STRING, paging.after()),
                Argument.of(
                        ORDER_BY,
                        TYPE_PROJECT_V_2_FIELD_ORDER,
                        arguments.orderBy() == null ? null : arguments.orderBy().toVariable()));
    }

    @Override
    public <R> Page<R> fields(final Paging paging, final Function<ProjectV2FieldConfigurationSelector, R> selection) {
        return fields(paging, ProjectV2ViewFieldsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String filter() {
        return cursor.get("filter", ScalarType.STRING);
    }

    @Override
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.get("fullDatabaseId", ScalarType.BIG_INTEGER);
    }

    @Deprecated
    @Override
    public <R> Page<R> groupBy(
            final Paging paging,
            final ProjectV2ViewGroupByFilter arguments,
            final Function<ProjectV2FieldSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(arguments, PARAM_ARGUMENTS);
        return cursor.page(
                "groupBy",
                child -> selection.apply(new ProjectV2FieldSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.first()),
                Argument.of(AFTER, TYPE_STRING, paging.after()),
                Argument.of(
                        ORDER_BY,
                        TYPE_PROJECT_V_2_FIELD_ORDER,
                        arguments.orderBy() == null ? null : arguments.orderBy().toVariable()));
    }

    @Deprecated
    @Override
    public <R> Page<R> groupBy(final Paging paging, final Function<ProjectV2FieldSelector, R> selection) {
        return groupBy(paging, ProjectV2ViewGroupByFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R> Page<R> groupByFields(
            final Paging paging,
            final ProjectV2ViewGroupByFieldsFilter arguments,
            final Function<ProjectV2FieldConfigurationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(arguments, PARAM_ARGUMENTS);
        return cursor.page(
                "groupByFields",
                child -> selection.apply(new ProjectV2FieldConfigurationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.first()),
                Argument.of(AFTER, TYPE_STRING, paging.after()),
                Argument.of(
                        ORDER_BY,
                        TYPE_PROJECT_V_2_FIELD_ORDER,
                        arguments.orderBy() == null ? null : arguments.orderBy().toVariable()));
    }

    @Override
    public <R> Page<R> groupByFields(
            final Paging paging, final Function<ProjectV2FieldConfigurationSelector, R> selection) {
        return groupByFields(
                paging, ProjectV2ViewGroupByFieldsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String id() {
        return cursor.getRequired("id", ScalarType.STRING);
    }

    @Override
    public ProjectV2ViewLayout layout() {
        return cursor.getRequired(
                "layout", ScalarType.enumeration(ProjectV2ViewLayout::of, ProjectV2ViewLayout.BOARD_LAYOUT));
    }

    @Override
    public String name() {
        return cursor.getRequired("name", ScalarType.STRING);
    }

    @Override
    public int number() {
        return cursor.getRequired("number", ScalarType.INT);
    }

    @Override
    public <R> R project(final Function<ProjectV2Selector, R> selection) {
        return cursor.objectRequired("project", child -> selection.apply(new ProjectV2SelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R> Page<R> sortBy(final Paging paging, final Function<ProjectV2SortBySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "sortBy",
                child -> selection.apply(new ProjectV2SortBySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.first()),
                Argument.of(AFTER, TYPE_STRING, paging.after()));
    }

    @Override
    public <R> Page<R> sortByFields(final Paging paging, final Function<ProjectV2SortByFieldSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "sortByFields",
                child -> selection.apply(new ProjectV2SortByFieldSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.first()),
                Argument.of(AFTER, TYPE_STRING, paging.after()));
    }

    @Override
    public Instant updatedAt() {
        return cursor.getRequired("updatedAt", ScalarType.INSTANT);
    }

    @Deprecated
    @Override
    public <R> Page<R> verticalGroupBy(
            final Paging paging,
            final ProjectV2ViewVerticalGroupByFilter arguments,
            final Function<ProjectV2FieldSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(arguments, PARAM_ARGUMENTS);
        return cursor.page(
                "verticalGroupBy",
                child -> selection.apply(new ProjectV2FieldSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.first()),
                Argument.of(AFTER, TYPE_STRING, paging.after()),
                Argument.of(
                        ORDER_BY,
                        TYPE_PROJECT_V_2_FIELD_ORDER,
                        arguments.orderBy() == null ? null : arguments.orderBy().toVariable()));
    }

    @Deprecated
    @Override
    public <R> Page<R> verticalGroupBy(final Paging paging, final Function<ProjectV2FieldSelector, R> selection) {
        return verticalGroupBy(
                paging, ProjectV2ViewVerticalGroupByFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R> Page<R> verticalGroupByFields(
            final Paging paging,
            final ProjectV2ViewVerticalGroupByFieldsFilter arguments,
            final Function<ProjectV2FieldConfigurationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(arguments, PARAM_ARGUMENTS);
        return cursor.page(
                "verticalGroupByFields",
                child -> selection.apply(new ProjectV2FieldConfigurationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.first()),
                Argument.of(AFTER, TYPE_STRING, paging.after()),
                Argument.of(
                        ORDER_BY,
                        TYPE_PROJECT_V_2_FIELD_ORDER,
                        arguments.orderBy() == null ? null : arguments.orderBy().toVariable()));
    }

    @Override
    public <R> Page<R> verticalGroupByFields(
            final Paging paging, final Function<ProjectV2FieldConfigurationSelector, R> selection) {
        return verticalGroupByFields(
                paging,
                ProjectV2ViewVerticalGroupByFieldsFilterBuilder.builder().build(),
                selection);
    }

    @Deprecated
    @Override
    public <R> Page<R> visibleFields(
            final Paging paging,
            final ProjectV2ViewVisibleFieldsFilter arguments,
            final Function<ProjectV2FieldSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(arguments, PARAM_ARGUMENTS);
        return cursor.page(
                "visibleFields",
                child -> selection.apply(new ProjectV2FieldSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.first()),
                Argument.of(AFTER, TYPE_STRING, paging.after()),
                Argument.of(
                        ORDER_BY,
                        TYPE_PROJECT_V_2_FIELD_ORDER,
                        arguments.orderBy() == null ? null : arguments.orderBy().toVariable()));
    }

    @Deprecated
    @Override
    public <R> Page<R> visibleFields(final Paging paging, final Function<ProjectV2FieldSelector, R> selection) {
        return visibleFields(
                paging, ProjectV2ViewVisibleFieldsFilterBuilder.builder().build(), selection);
    }
}
