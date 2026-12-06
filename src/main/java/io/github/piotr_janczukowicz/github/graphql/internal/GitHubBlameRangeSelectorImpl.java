package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlameRangeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubBlameRangeSelectorImpl implements GitHubBlameRangeSelector {

    private final Cursor cursor;

    GitHubBlameRangeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int age() {
        return cursor.requiredScalar("age", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R commit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.requiredObject("commit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public int endingLine() {
        return cursor.requiredScalar("endingLine", LeafType.INT);
    }

    @Override
    public int startingLine() {
        return cursor.requiredScalar("startingLine", LeafType.INT);
    }
}
