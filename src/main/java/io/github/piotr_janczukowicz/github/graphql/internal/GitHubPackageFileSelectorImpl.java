package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageFileSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPackageFileSelectorImpl implements GitHubPackageFileSelector {

    private final Cursor cursor;

    GitHubPackageFileSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable String md5() {
        return cursor.scalar("md5", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R packageVersion(
            final Function<GitHubPackageVersionSelector, R> selection) {
        return cursor.object("packageVersion", child -> selection.apply(new GitHubPackageVersionSelectorImpl(child)));
    }

    @Override
    public @Nullable String sha1() {
        return cursor.scalar("sha1", LeafType.STRING);
    }

    @Override
    public @Nullable String sha256() {
        return cursor.scalar("sha256", LeafType.STRING);
    }

    @Override
    public @Nullable Integer size() {
        return cursor.scalar("size", LeafType.INT);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
