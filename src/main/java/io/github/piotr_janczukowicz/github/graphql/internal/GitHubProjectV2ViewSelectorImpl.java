package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SortByFieldSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SortBySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewGroupByFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewGroupByFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewGroupByFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewGroupByFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewLayout;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewVerticalGroupByFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewVerticalGroupByFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewVerticalGroupByFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewVisibleFieldsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ViewVisibleFieldsFilterBuilder;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2ViewSelectorImpl implements GitHubProjectV2ViewSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String TYPE_PROJECT_V_2_FIELD_ORDER = "ProjectV2FieldOrder";
    private static final String PARAM_PAGING = "paging";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String ORDER_BY = "orderBy";

    private final Cursor cursor;

    GitHubProjectV2ViewSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R configuration(
            final Function<GitHubProjectV2ViewConfigurationSelector, R> selection) {
        return cursor.requiredObject(
                "configuration", child -> selection.apply(new GitHubProjectV2ViewConfigurationSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> fields(
            final Paging paging,
            final GitHubProjectV2ViewFieldsFilter filter,
            final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "fields",
                child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        TYPE_PROJECT_V_2_FIELD_ORDER,
                        filter.orderBy(),
                        GitHubProjectV2FieldOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> fields(
            final Paging paging, final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        return fields(paging, GitHubProjectV2ViewFieldsFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String filter() {
        return cursor.scalar(PARAM_FILTER, LeafType.STRING);
    }

    @Override
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.scalar("fullDatabaseId", LeafType.BIG_INTEGER);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> groupBy(
            final Paging paging,
            final GitHubProjectV2ViewGroupByFilter filter,
            final Function<GitHubProjectV2FieldSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "groupBy",
                child -> selection.apply(new GitHubProjectV2FieldSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        TYPE_PROJECT_V_2_FIELD_ORDER,
                        filter.orderBy(),
                        GitHubProjectV2FieldOrder::toVariable));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> groupBy(
            final Paging paging, final Function<GitHubProjectV2FieldSelector, R> selection) {
        return groupBy(paging, GitHubProjectV2ViewGroupByFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groupByFields(
            final Paging paging,
            final GitHubProjectV2ViewGroupByFieldsFilter filter,
            final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "groupByFields",
                child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        TYPE_PROJECT_V_2_FIELD_ORDER,
                        filter.orderBy(),
                        GitHubProjectV2FieldOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> groupByFields(
            final Paging paging, final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        return groupByFields(
                paging, GitHubProjectV2ViewGroupByFieldsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitHubProjectV2ViewLayout layout() {
        return cursor.requiredScalar(
                "layout", LeafType.ofEnum(GitHubProjectV2ViewLayout::of, GitHubProjectV2ViewLayout.BOARD_LAYOUT));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public int number() {
        return cursor.requiredScalar("number", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitHubProjectV2Selector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitHubProjectV2SelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> sortBy(
            final Paging paging, final Function<GitHubProjectV2SortBySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "sortBy",
                child -> selection.apply(new GitHubProjectV2SortBySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sortByFields(
            final Paging paging, final Function<GitHubProjectV2SortByFieldSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "sortByFields",
                child -> selection.apply(new GitHubProjectV2SortByFieldSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> verticalGroupBy(
            final Paging paging,
            final GitHubProjectV2ViewVerticalGroupByFilter filter,
            final Function<GitHubProjectV2FieldSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "verticalGroupBy",
                child -> selection.apply(new GitHubProjectV2FieldSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        TYPE_PROJECT_V_2_FIELD_ORDER,
                        filter.orderBy(),
                        GitHubProjectV2FieldOrder::toVariable));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> verticalGroupBy(
            final Paging paging, final Function<GitHubProjectV2FieldSelector, R> selection) {
        return verticalGroupBy(
                paging,
                GitHubProjectV2ViewVerticalGroupByFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> verticalGroupByFields(
            final Paging paging,
            final GitHubProjectV2ViewVerticalGroupByFieldsFilter filter,
            final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "verticalGroupByFields",
                child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        TYPE_PROJECT_V_2_FIELD_ORDER,
                        filter.orderBy(),
                        GitHubProjectV2FieldOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> verticalGroupByFields(
            final Paging paging, final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        return verticalGroupByFields(
                paging,
                GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder.builder().build(),
                selection);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> visibleFields(
            final Paging paging,
            final GitHubProjectV2ViewVisibleFieldsFilter filter,
            final Function<GitHubProjectV2FieldSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.page(
                "visibleFields",
                child -> selection.apply(new GitHubProjectV2FieldSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of(
                        ORDER_BY,
                        TYPE_PROJECT_V_2_FIELD_ORDER,
                        filter.orderBy(),
                        GitHubProjectV2FieldOrder::toVariable));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> visibleFields(
            final Paging paging, final Function<GitHubProjectV2FieldSelector, R> selection) {
        return visibleFields(
                paging, GitHubProjectV2ViewVisibleFieldsFilterBuilder.builder().build(), selection);
    }
}
