package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubFileExtensionRestrictionParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitHubFileExtensionRestrictionParametersSelectorImpl
        implements GitHubFileExtensionRestrictionParametersSelector {

    private final Cursor cursor;

    GitHubFileExtensionRestrictionParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> restrictedFileExtensions() {
        return cursor.requiredScalarList("restrictedFileExtensions", LeafType.STRING);
    }
}
