package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemContentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldValueOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldValuesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemFieldValuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2ItemSelectorImpl implements GitHubProjectV2ItemSelector {

    private final Cursor cursor;

    GitHubProjectV2ItemSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R content(
            final Function<GitHubProjectV2ItemContentSelector, R> selection) {
        return cursor.object("content", child -> selection.apply(new GitHubProjectV2ItemContentSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R creator(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("creator", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R fieldValueByName(
            final String name, final Function<GitHubProjectV2ItemFieldValueSelector, R> selection) {
        requireNonNull(name, "name");
        return cursor.object(
                "fieldValueByName",
                child -> selection.apply(new GitHubProjectV2ItemFieldValueSelectorImpl(child)),
                Argument.of("name", "String!", name));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> fieldValues(
            final Paging paging,
            final GitHubProjectV2ItemFieldValuesFilter filter,
            final Function<GitHubProjectV2ItemFieldValueSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "fieldValues",
                child -> selection.apply(new GitHubProjectV2ItemFieldValueSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "orderBy",
                        "ProjectV2ItemFieldValueOrder",
                        filter.orderBy(),
                        GitHubProjectV2ItemFieldValueOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> fieldValues(
            final Paging paging, final Function<GitHubProjectV2ItemFieldValueSelector, R> selection) {
        return fieldValues(
                paging, GitHubProjectV2ItemFieldValuesFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.scalar("fullDatabaseId", LeafType.BIG_INTEGER);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isArchived() {
        return cursor.requiredScalar("isArchived", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitHubProjectV2Selector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitHubProjectV2SelectorImpl(child)));
    }

    @Override
    public GitHubProjectV2ItemType type() {
        return cursor.requiredScalar(
                "type", LeafType.ofEnum(GitHubProjectV2ItemType::of, GitHubProjectV2ItemType.DRAFT_ISSUE));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
