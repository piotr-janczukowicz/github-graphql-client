package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryReferenceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubSecurityAdvisoryReferenceSelectorImpl implements GitHubSecurityAdvisoryReferenceSelector {

    private final Cursor cursor;

    GitHubSecurityAdvisoryReferenceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
