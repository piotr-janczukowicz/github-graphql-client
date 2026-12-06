package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowFileReferenceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubWorkflowFileReferenceSelectorImpl implements GitHubWorkflowFileReferenceSelector {

    private final Cursor cursor;

    GitHubWorkflowFileReferenceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public @Nullable String ref() {
        return cursor.scalar("ref", LeafType.STRING);
    }

    @Override
    public int repositoryId() {
        return cursor.requiredScalar("repositoryId", LeafType.INT);
    }

    @Override
    public @Nullable String sha() {
        return cursor.scalar("sha", LeafType.STRING);
    }
}
