package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBlobSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubBlobSelectorImpl implements GitHubBlobSelector {

    private final Cursor cursor;

    GitHubBlobSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String abbreviatedOid() {
        return cursor.requiredScalar("abbreviatedOid", LeafType.STRING);
    }

    @Override
    public int byteSize() {
        return cursor.requiredScalar("byteSize", LeafType.INT);
    }

    @Override
    public String commitResourcePath() {
        return cursor.requiredScalar("commitResourcePath", LeafType.STRING);
    }

    @Override
    public String commitUrl() {
        return cursor.requiredScalar("commitUrl", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Boolean isBinary() {
        return cursor.scalar("isBinary", LeafType.BOOLEAN);
    }

    @Override
    public boolean isTruncated() {
        return cursor.requiredScalar("isTruncated", LeafType.BOOLEAN);
    }

    @Override
    public String oid() {
        return cursor.requiredScalar("oid", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public @Nullable String text() {
        return cursor.scalar("text", LeafType.STRING);
    }
}
