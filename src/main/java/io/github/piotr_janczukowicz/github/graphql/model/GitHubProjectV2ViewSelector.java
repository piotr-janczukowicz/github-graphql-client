package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2ViewSelector {

    <R extends @Nullable Object> R configuration(Function<GitHubProjectV2ViewConfigurationSelector, R> selection);

    Instant createdAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    <R extends @Nullable Object> Connection<R> fields(
            Paging paging,
            GitHubProjectV2ViewFieldsFilter filter,
            Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> fields(
            Paging paging, Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    @Nullable String filter();

    @Nullable BigInteger fullDatabaseId();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> groupBy(
            Paging paging,
            GitHubProjectV2ViewGroupByFilter filter,
            Function<GitHubProjectV2FieldSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> groupBy(
            Paging paging, Function<GitHubProjectV2FieldSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groupByFields(
            Paging paging,
            GitHubProjectV2ViewGroupByFieldsFilter filter,
            Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> groupByFields(
            Paging paging, Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    String id();

    GitHubProjectV2ViewLayout layout();

    String name();

    int number();

    <R extends @Nullable Object> R project(Function<GitHubProjectV2Selector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> sortBy(
            Paging paging, Function<GitHubProjectV2SortBySelector, R> selection);

    <R extends @Nullable Object> Connection<R> sortByFields(
            Paging paging, Function<GitHubProjectV2SortByFieldSelector, R> selection);

    Instant updatedAt();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> verticalGroupBy(
            Paging paging,
            GitHubProjectV2ViewVerticalGroupByFilter filter,
            Function<GitHubProjectV2FieldSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> verticalGroupBy(
            Paging paging, Function<GitHubProjectV2FieldSelector, R> selection);

    <R extends @Nullable Object> Connection<R> verticalGroupByFields(
            Paging paging,
            GitHubProjectV2ViewVerticalGroupByFieldsFilter filter,
            Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> verticalGroupByFields(
            Paging paging, Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> visibleFields(
            Paging paging,
            GitHubProjectV2ViewVisibleFieldsFilter filter,
            Function<GitHubProjectV2FieldSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> Connection<R> visibleFields(
            Paging paging, Function<GitHubProjectV2FieldSelector, R> selection);
}
