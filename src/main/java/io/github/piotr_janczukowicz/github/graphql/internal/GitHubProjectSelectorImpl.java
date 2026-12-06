package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardArchivedState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectColumnSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectPendingCardsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectPendingCardsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectProgressSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectSelectorImpl implements GitHubProjectSelector {

    private final Cursor cursor;

    GitHubProjectSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated
    @Override
    public @Nullable String body() {
        return cursor.scalar("body", LeafType.STRING);
    }

    @Deprecated
    @Override
    public String bodyHTML() {
        return cursor.requiredScalar("bodyHTML", LeafType.STRING);
    }

    @Override
    public boolean closed() {
        return cursor.requiredScalar("closed", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Instant closedAt() {
        return cursor.scalar("closedAt", LeafType.INSTANT);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> columns(
            final Paging paging, final Function<GitHubProjectColumnSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "columns",
                child -> selection.apply(new GitHubProjectColumnSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Deprecated
    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R creator(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("creator", child -> selection.apply(new GitHubActorSelectorImpl(child)));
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
    public int number() {
        return cursor.requiredScalar("number", LeafType.INT);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> R owner(final Function<GitHubProjectOwnerSelector, R> selection) {
        return cursor.requiredObject("owner", child -> selection.apply(new GitHubProjectOwnerSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> Connection<R> pendingCards(
            final Paging paging,
            final GitHubProjectPendingCardsFilter filter,
            final Function<GitHubProjectCardSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "pendingCards",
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
    public <R extends @Nullable Object> Connection<R> pendingCards(
            final Paging paging, final Function<GitHubProjectCardSelector, R> selection) {
        return pendingCards(
                paging, GitHubProjectPendingCardsFilterBuilder.builder().build(), selection);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> R progress(final Function<GitHubProjectProgressSelector, R> selection) {
        return cursor.requiredObject(
                "progress", child -> selection.apply(new GitHubProjectProgressSelectorImpl(child)));
    }

    @Deprecated
    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Deprecated
    @Override
    public GitHubProjectState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitHubProjectState::of, GitHubProjectState.CLOSED));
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

    @Override
    public boolean viewerCanClose() {
        return cursor.requiredScalar("viewerCanClose", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanReopen() {
        return cursor.requiredScalar("viewerCanReopen", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanUpdate() {
        return cursor.requiredScalar("viewerCanUpdate", LeafType.BOOLEAN);
    }
}
