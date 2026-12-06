package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryNameConditionTargetSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitHubRepositoryNameConditionTargetSelectorImpl implements GitHubRepositoryNameConditionTargetSelector {

    private final Cursor cursor;

    GitHubRepositoryNameConditionTargetSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> exclude() {
        return cursor.requiredScalarList("exclude", LeafType.STRING);
    }

    @Override
    public List<String> include() {
        return cursor.requiredScalarList("include", LeafType.STRING);
    }

    @Override
    public boolean isProtected() {
        return cursor.requiredScalar("protected", LeafType.BOOLEAN);
    }
}
