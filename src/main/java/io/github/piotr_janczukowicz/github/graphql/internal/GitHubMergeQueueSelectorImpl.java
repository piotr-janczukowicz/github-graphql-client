package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueEntrySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeQueueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubMergeQueueSelectorImpl implements GitHubMergeQueueSelector {

    private final Cursor cursor;

    GitHubMergeQueueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R configuration(
            final Function<GitHubMergeQueueConfigurationSelector, R> selection) {
        return cursor.object(
                "configuration", child -> selection.apply(new GitHubMergeQueueConfigurationSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> entries(
            final Paging paging, final Function<GitHubMergeQueueEntrySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "entries",
                child -> selection.apply(new GitHubMergeQueueEntrySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Integer nextEntryEstimatedTimeToMerge() {
        return cursor.scalar("nextEntryEstimatedTimeToMerge", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
