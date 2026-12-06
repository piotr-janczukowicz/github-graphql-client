package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContributingGuidelinesSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubContributingGuidelinesSelectorImpl implements GitHubContributingGuidelinesSelector {

    private final Cursor cursor;

    GitHubContributingGuidelinesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String body() {
        return cursor.scalar("body", LeafType.STRING);
    }

    @Override
    public @Nullable String resourcePath() {
        return cursor.scalar("resourcePath", LeafType.STRING);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
