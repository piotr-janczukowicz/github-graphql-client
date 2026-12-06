package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequiredStatusChecksParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStatusCheckConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRequiredStatusChecksParametersSelectorImpl implements GitHubRequiredStatusChecksParametersSelector {

    private final Cursor cursor;

    GitHubRequiredStatusChecksParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean doNotEnforceOnCreate() {
        return cursor.requiredScalar("doNotEnforceOnCreate", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> requiredStatusChecks(
            final Function<GitHubStatusCheckConfigurationSelector, R> selection) {
        return cursor.requiredList(
                "requiredStatusChecks",
                child -> selection.apply(new GitHubStatusCheckConfigurationSelectorImpl(child)));
    }

    @Override
    public boolean strictRequiredStatusChecksPolicy() {
        return cursor.requiredScalar("strictRequiredStatusChecksPolicy", LeafType.BOOLEAN);
    }
}
