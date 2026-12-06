package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeployKeySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitHubDeployKeySelectorImpl implements GitHubDeployKeySelector {

    private final Cursor cursor;

    GitHubDeployKeySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String key() {
        return cursor.requiredScalar("key", LeafType.STRING);
    }

    @Override
    public boolean readOnly() {
        return cursor.requiredScalar("readOnly", LeafType.BOOLEAN);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public boolean verified() {
        return cursor.requiredScalar("verified", LeafType.BOOLEAN);
    }
}
