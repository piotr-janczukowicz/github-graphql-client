package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorLocationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubActorLocationSelectorImpl implements GitHubActorLocationSelector {

    private final Cursor cursor;

    GitHubActorLocationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String city() {
        return cursor.scalar("city", LeafType.STRING);
    }

    @Override
    public @Nullable String country() {
        return cursor.scalar("country", LeafType.STRING);
    }

    @Override
    public @Nullable String countryCode() {
        return cursor.scalar("countryCode", LeafType.STRING);
    }

    @Override
    public @Nullable String region() {
        return cursor.scalar("region", LeafType.STRING);
    }

    @Override
    public @Nullable String regionCode() {
        return cursor.scalar("regionCode", LeafType.STRING);
    }
}
