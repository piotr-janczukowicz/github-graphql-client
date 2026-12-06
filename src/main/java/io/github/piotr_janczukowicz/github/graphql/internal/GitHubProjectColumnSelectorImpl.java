package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardArchivedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnCardsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnCardsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnPurpose;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectColumnSelectorImpl implements GitHubProjectColumnSelector {

    private final Cursor cursor;

    GitHubProjectColumnSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> cards(
            final Paging paging,
            final GitHubProjectColumnCardsFilter filter,
            final Function<GitHubProjectCardSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "cards",
                child -> selection.apply(new GitHubProjectCardSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "archivedStates",
                        "[ProjectCardArchivedState]",
                        filter.archivedStates(),
                        GitHubProjectCardArchivedState::value));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> cards(
            final Paging paging, final Function<GitHubProjectCardSelector, R> selection) {
        return cards(paging, GitHubProjectColumnCardsFilterBuilder.builder().build(), selection);
    }

    @Deprecated
    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Deprecated
    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Deprecated
    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> R project(final Function<GitHubProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitHubProjectSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public @Nullable GitHubProjectColumnPurpose purpose() {
        return cursor.scalar(
                "purpose", LeafType.ofEnum(GitHubProjectColumnPurpose::of, GitHubProjectColumnPurpose.DONE));
    }

    @Deprecated
    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Deprecated
    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Deprecated
    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
