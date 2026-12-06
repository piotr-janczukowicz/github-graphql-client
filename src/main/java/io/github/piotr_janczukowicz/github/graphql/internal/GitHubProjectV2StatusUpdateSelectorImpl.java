package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2Selector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusUpdateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2StatusUpdateStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2StatusUpdateSelectorImpl implements GitHubProjectV2StatusUpdateSelector {

    private final Cursor cursor;

    GitHubProjectV2StatusUpdateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String body() {
        return cursor.scalar("body", LeafType.STRING);
    }

    @Override
    public @Nullable String bodyHTML() {
        return cursor.scalar("bodyHTML", LeafType.STRING);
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
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.scalar("fullDatabaseId", LeafType.BIG_INTEGER);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitHubProjectV2Selector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitHubProjectV2SelectorImpl(child)));
    }

    @Override
    public @Nullable LocalDate startDate() {
        return cursor.scalar("startDate", LeafType.LOCAL_DATE);
    }

    @Override
    public @Nullable GitHubProjectV2StatusUpdateStatus status() {
        return cursor.scalar(
                "status",
                LeafType.ofEnum(GitHubProjectV2StatusUpdateStatus::of, GitHubProjectV2StatusUpdateStatus.AT_RISK));
    }

    @Override
    public @Nullable LocalDate targetDate() {
        return cursor.scalar("targetDate", LeafType.LOCAL_DATE);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
