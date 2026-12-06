package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowState;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubWorkflowSelectorImpl implements GitHubWorkflowSelector {

    private final Cursor cursor;

    GitHubWorkflowSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> runs(
            final Paging paging,
            final GitHubWorkflowRunsFilter filter,
            final Function<GitHubWorkflowRunSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "runs",
                child -> selection.apply(new GitHubWorkflowRunSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "WorkflowRunOrder", filter.orderBy(), GitHubWorkflowRunOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> runs(
            final Paging paging, final Function<GitHubWorkflowRunSelector, R> selection) {
        return runs(paging, GitHubWorkflowRunsFilterBuilder.builder().build(), selection);
    }

    @Override
    public GitHubWorkflowState state() {
        return cursor.requiredScalar("state", LeafType.ofEnum(GitHubWorkflowState::of, GitHubWorkflowState.ACTIVE));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
