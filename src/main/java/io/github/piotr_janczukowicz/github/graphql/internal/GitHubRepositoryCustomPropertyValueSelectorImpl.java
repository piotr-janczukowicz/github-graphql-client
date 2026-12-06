package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertyValueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubRepositoryCustomPropertyValueSelectorImpl implements GitHubRepositoryCustomPropertyValueSelector {

    private final Cursor cursor;

    GitHubRepositoryCustomPropertyValueSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String propertyName() {
        return cursor.requiredScalar("propertyName", LeafType.STRING);
    }

    @Override
    public GitHubCustomPropertyValue value() {
        return cursor.requiredScalar(
                "value", LeafType.ofValueUnion(GitHubCustomPropertyValue.class, GitHubCustomPropertyValue.of("")));
    }
}
