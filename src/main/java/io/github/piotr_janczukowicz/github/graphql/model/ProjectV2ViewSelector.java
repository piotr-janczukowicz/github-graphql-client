package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.github.graphql.Page;
import io.github.piotr_janczukowicz.github.graphql.Paging;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface ProjectV2ViewSelector {

    <R> R configuration(Function<ProjectV2ViewConfigurationSelector, R> selection);

    Instant createdAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    <R> Page<R> fields(
            Paging paging,
            ProjectV2ViewFieldsFilter arguments,
            Function<ProjectV2FieldConfigurationSelector, R> selection);

    <R> Page<R> fields(Paging paging, Function<ProjectV2FieldConfigurationSelector, R> selection);

    @Nullable String filter();

    @Nullable BigInteger fullDatabaseId();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> groupBy(
            Paging paging, ProjectV2ViewGroupByFilter arguments, Function<ProjectV2FieldSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> groupBy(Paging paging, Function<ProjectV2FieldSelector, R> selection);

    <R> Page<R> groupByFields(
            Paging paging,
            ProjectV2ViewGroupByFieldsFilter arguments,
            Function<ProjectV2FieldConfigurationSelector, R> selection);

    <R> Page<R> groupByFields(Paging paging, Function<ProjectV2FieldConfigurationSelector, R> selection);

    String id();

    ProjectV2ViewLayout layout();

    String name();

    int number();

    <R> R project(Function<ProjectV2Selector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> sortBy(Paging paging, Function<ProjectV2SortBySelector, R> selection);

    <R> Page<R> sortByFields(Paging paging, Function<ProjectV2SortByFieldSelector, R> selection);

    Instant updatedAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> verticalGroupBy(
            Paging paging, ProjectV2ViewVerticalGroupByFilter arguments, Function<ProjectV2FieldSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> verticalGroupBy(Paging paging, Function<ProjectV2FieldSelector, R> selection);

    <R> Page<R> verticalGroupByFields(
            Paging paging,
            ProjectV2ViewVerticalGroupByFieldsFilter arguments,
            Function<ProjectV2FieldConfigurationSelector, R> selection);

    <R> Page<R> verticalGroupByFields(Paging paging, Function<ProjectV2FieldConfigurationSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> visibleFields(
            Paging paging, ProjectV2ViewVisibleFieldsFilter arguments, Function<ProjectV2FieldSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> Page<R> visibleFields(Paging paging, Function<ProjectV2FieldSelector, R> selection);
}
