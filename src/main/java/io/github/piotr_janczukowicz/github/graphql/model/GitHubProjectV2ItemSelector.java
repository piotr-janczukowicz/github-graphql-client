package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2ItemSelector {

    <R extends @Nullable Object> @Nullable R content(Function<GitHubProjectV2ItemContentSelector, R> selection);

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitHubActorSelector, R> selection);

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    @Nullable Integer databaseId();

    <R extends @Nullable Object> @Nullable R fieldValueByName(
            String name, Function<GitHubProjectV2ItemFieldValueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> fieldValues(
            Paging paging,
            GitHubProjectV2ItemFieldValuesFilter filter,
            Function<GitHubProjectV2ItemFieldValueSelector, R> selection);

    <R extends @Nullable Object> Connection<R> fieldValues(
            Paging paging, Function<GitHubProjectV2ItemFieldValueSelector, R> selection);

    @Nullable BigInteger fullDatabaseId();

    String id();

    boolean isArchived();

    <R extends @Nullable Object> R project(Function<GitHubProjectV2Selector, R> selection);

    GitHubProjectV2ItemType type();

    Instant updatedAt();
}
