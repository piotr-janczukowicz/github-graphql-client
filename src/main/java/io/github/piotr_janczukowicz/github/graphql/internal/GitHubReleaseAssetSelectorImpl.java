package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseAssetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubReleaseAssetSelectorImpl implements GitHubReleaseAssetSelector {

    private final Cursor cursor;

    GitHubReleaseAssetSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String contentType() {
        return cursor.requiredScalar("contentType", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String digest() {
        return cursor.scalar("digest", LeafType.STRING);
    }

    @Override
    public int downloadCount() {
        return cursor.requiredScalar("downloadCount", LeafType.INT);
    }

    @Override
    public String downloadUrl() {
        return cursor.requiredScalar("downloadUrl", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R release(final Function<GitHubReleaseSelector, R> selection) {
        return cursor.object("release", child -> selection.apply(new GitHubReleaseSelectorImpl(child)));
    }

    @Override
    public int size() {
        return cursor.requiredScalar("size", LeafType.INT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R uploadedBy(final Function<GitHubUserSelector, R> selection) {
        return cursor.requiredObject("uploadedBy", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
