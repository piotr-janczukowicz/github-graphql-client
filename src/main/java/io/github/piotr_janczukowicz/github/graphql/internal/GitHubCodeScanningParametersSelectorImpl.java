package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeScanningParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeScanningToolSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCodeScanningParametersSelectorImpl implements GitHubCodeScanningParametersSelector {

    private final Cursor cursor;

    GitHubCodeScanningParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> codeScanningTools(
            final Function<GitHubCodeScanningToolSelector, R> selection) {
        return cursor.requiredList(
                "codeScanningTools", child -> selection.apply(new GitHubCodeScanningToolSelectorImpl(child)));
    }
}
