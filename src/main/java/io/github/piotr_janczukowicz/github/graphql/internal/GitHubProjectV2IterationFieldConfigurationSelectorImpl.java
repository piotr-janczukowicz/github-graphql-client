package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2IterationFieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2IterationFieldIterationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2IterationFieldConfigurationSelectorImpl
        implements GitHubProjectV2IterationFieldConfigurationSelector {

    private final Cursor cursor;

    GitHubProjectV2IterationFieldConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> completedIterations(
            final Function<GitHubProjectV2IterationFieldIterationSelector, R> selection) {
        return cursor.requiredList(
                "completedIterations",
                child -> selection.apply(new GitHubProjectV2IterationFieldIterationSelectorImpl(child)));
    }

    @Override
    public int duration() {
        return cursor.requiredScalar("duration", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> iterations(
            final Function<GitHubProjectV2IterationFieldIterationSelector, R> selection) {
        return cursor.requiredList(
                "iterations", child -> selection.apply(new GitHubProjectV2IterationFieldIterationSelectorImpl(child)));
    }

    @Override
    public int startDay() {
        return cursor.requiredScalar("startDay", LeafType.INT);
    }
}
