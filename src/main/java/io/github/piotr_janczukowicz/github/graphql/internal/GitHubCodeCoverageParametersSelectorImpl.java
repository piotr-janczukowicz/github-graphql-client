package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCodeCoverageParametersSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubCodeCoverageParametersSelectorImpl implements GitHubCodeCoverageParametersSelector {

    private final Cursor cursor;

    GitHubCodeCoverageParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double maxCoverageDrop() {
        return cursor.scalar("maxCoverageDrop", LeafType.FLOAT);
    }

    @Override
    public @Nullable Double minimumCoverage() {
        return cursor.scalar("minimumCoverage", LeafType.FLOAT);
    }
}
