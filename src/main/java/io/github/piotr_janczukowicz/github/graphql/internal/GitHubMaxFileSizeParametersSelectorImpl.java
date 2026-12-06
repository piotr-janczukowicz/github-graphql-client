package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMaxFileSizeParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitHubMaxFileSizeParametersSelectorImpl implements GitHubMaxFileSizeParametersSelector {

    private final Cursor cursor;

    GitHubMaxFileSizeParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> ignoredFilePaths() {
        return cursor.scalarList("ignoredFilePaths", LeafType.STRING);
    }

    @Override
    public int maxFileSize() {
        return cursor.requiredScalar("maxFileSize", LeafType.INT);
    }
}
