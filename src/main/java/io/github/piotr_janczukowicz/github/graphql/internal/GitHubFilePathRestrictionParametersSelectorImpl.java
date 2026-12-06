package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubFilePathRestrictionParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitHubFilePathRestrictionParametersSelectorImpl implements GitHubFilePathRestrictionParametersSelector {

    private final Cursor cursor;

    GitHubFilePathRestrictionParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> ignoredFilePaths() {
        return cursor.scalarList("ignoredFilePaths", LeafType.STRING);
    }

    @Override
    public List<String> restrictedFilePaths() {
        return cursor.requiredScalarList("restrictedFilePaths", LeafType.STRING);
    }
}
