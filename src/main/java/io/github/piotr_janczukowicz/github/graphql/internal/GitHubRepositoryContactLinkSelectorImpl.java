package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryContactLinkSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubRepositoryContactLinkSelectorImpl implements GitHubRepositoryContactLinkSelector {

    private final Cursor cursor;

    GitHubRepositoryContactLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String about() {
        return cursor.requiredScalar("about", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
