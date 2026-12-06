package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowFileReferenceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowsParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubWorkflowsParametersSelectorImpl implements GitHubWorkflowsParametersSelector {

    private final Cursor cursor;

    GitHubWorkflowsParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean doNotEnforceOnCreate() {
        return cursor.requiredScalar("doNotEnforceOnCreate", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> workflows(
            final Function<GitHubWorkflowFileReferenceSelector, R> selection) {
        return cursor.requiredList(
                "workflows", child -> selection.apply(new GitHubWorkflowFileReferenceSelectorImpl(child)));
    }
}
