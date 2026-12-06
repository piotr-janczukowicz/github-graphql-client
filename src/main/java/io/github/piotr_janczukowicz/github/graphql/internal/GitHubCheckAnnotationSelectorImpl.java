package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckAnnotationLevel;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckAnnotationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCheckAnnotationSpanSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCheckAnnotationSelectorImpl implements GitHubCheckAnnotationSelector {

    private final Cursor cursor;

    GitHubCheckAnnotationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitHubCheckAnnotationLevel annotationLevel() {
        return cursor.scalar(
                "annotationLevel", LeafType.ofEnum(GitHubCheckAnnotationLevel::of, GitHubCheckAnnotationLevel.FAILURE));
    }

    @Override
    public String blobUrl() {
        return cursor.requiredScalar("blobUrl", LeafType.STRING);
    }

    @Deprecated
    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.scalar("fullDatabaseId", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> R location(final Function<GitHubCheckAnnotationSpanSelector, R> selection) {
        return cursor.requiredObject(
                "location", child -> selection.apply(new GitHubCheckAnnotationSpanSelectorImpl(child)));
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public @Nullable String rawDetails() {
        return cursor.scalar("rawDetails", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }
}
