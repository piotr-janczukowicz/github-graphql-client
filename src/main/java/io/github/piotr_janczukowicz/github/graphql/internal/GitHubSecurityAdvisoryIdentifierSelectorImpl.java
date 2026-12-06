package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryIdentifierSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubSecurityAdvisoryIdentifierSelectorImpl implements GitHubSecurityAdvisoryIdentifierSelector {

    private final Cursor cursor;

    GitHubSecurityAdvisoryIdentifierSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String type() {
        return cursor.requiredScalar("type", LeafType.STRING);
    }

    @Override
    public String value() {
        return cursor.requiredScalar("value", LeafType.STRING);
    }
}
