package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryPackageVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubSecurityAdvisoryPackageVersionSelectorImpl implements GitHubSecurityAdvisoryPackageVersionSelector {

    private final Cursor cursor;

    GitHubSecurityAdvisoryPackageVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String identifier() {
        return cursor.requiredScalar("identifier", LeafType.STRING);
    }
}
