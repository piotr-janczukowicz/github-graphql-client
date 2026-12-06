package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubContentWarningSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubContentWarningSelectorImpl implements GitHubContentWarningSelector {

    private final Cursor cursor;

    GitHubContentWarningSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String category() {
        return cursor.requiredScalar("category", LeafType.STRING);
    }

    @Override
    public @Nullable String customSubCategory() {
        return cursor.scalar("customSubCategory", LeafType.STRING);
    }

    @Override
    public @Nullable String subCategory() {
        return cursor.scalar("subCategory", LeafType.STRING);
    }

    @Override
    public @Nullable String subTitle() {
        return cursor.scalar("subTitle", LeafType.STRING);
    }

    @Override
    public String title() {
        return cursor.requiredScalar("title", LeafType.STRING);
    }

    @Override
    public String type() {
        return cursor.requiredScalar("type", LeafType.STRING);
    }
}
