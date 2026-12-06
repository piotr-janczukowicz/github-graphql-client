package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRateLimitSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitHubRateLimitSelectorImpl implements GitHubRateLimitSelector {

    private final Cursor cursor;

    GitHubRateLimitSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int cost() {
        return cursor.requiredScalar("cost", LeafType.INT);
    }

    @Override
    public int limit() {
        return cursor.requiredScalar("limit", LeafType.INT);
    }

    @Override
    public int nodeCount() {
        return cursor.requiredScalar("nodeCount", LeafType.INT);
    }

    @Override
    public int remaining() {
        return cursor.requiredScalar("remaining", LeafType.INT);
    }

    @Override
    public Instant resetAt() {
        return cursor.requiredScalar("resetAt", LeafType.INSTANT);
    }

    @Override
    public int used() {
        return cursor.requiredScalar("used", LeafType.INT);
    }
}
