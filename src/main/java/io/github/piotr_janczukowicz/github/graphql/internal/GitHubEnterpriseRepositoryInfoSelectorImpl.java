package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubEnterpriseRepositoryInfoSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitHubEnterpriseRepositoryInfoSelectorImpl implements GitHubEnterpriseRepositoryInfoSelector {

    private final Cursor cursor;

    GitHubEnterpriseRepositoryInfoSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isPrivate() {
        return cursor.requiredScalar("isPrivate", LeafType.BOOLEAN);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String nameWithOwner() {
        return cursor.requiredScalar("nameWithOwner", LeafType.STRING);
    }
}
