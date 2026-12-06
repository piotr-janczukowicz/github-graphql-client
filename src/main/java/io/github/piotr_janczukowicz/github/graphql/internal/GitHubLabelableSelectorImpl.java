package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelableLabelsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelableLabelsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelableSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubLabelableSelectorImpl implements GitHubLabelableSelector {

    private final Cursor cursor;

    GitHubLabelableSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> labels(
            final Paging paging,
            final GitHubLabelableLabelsFilter filter,
            final Function<GitHubLabelSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "labels",
                child -> selection.apply(new GitHubLabelSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "LabelOrder", filter.orderBy(), GitHubLabelOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> labels(
            final Paging paging, final Function<GitHubLabelSelector, R> selection) {
        return labels(paging, GitHubLabelableLabelsFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean viewerCanLabel() {
        return cursor.requiredScalar("viewerCanLabel", LeafType.BOOLEAN);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubLabelableSelector.class, type, selection);
    }
}
