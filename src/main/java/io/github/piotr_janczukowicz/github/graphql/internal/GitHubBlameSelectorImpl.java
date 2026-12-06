package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlameRangeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlameSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubBlameSelectorImpl implements GitHubBlameSelector {

    private final Cursor cursor;

    GitHubBlameSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> ranges(final Function<GitHubBlameRangeSelector, R> selection) {
        return cursor.requiredList("ranges", child -> selection.apply(new GitHubBlameRangeSelectorImpl(child)));
    }
}
