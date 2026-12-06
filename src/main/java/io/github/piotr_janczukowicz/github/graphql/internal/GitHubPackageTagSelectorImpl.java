package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageTagSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPackageTagSelectorImpl implements GitHubPackageTagSelector {

    private final Cursor cursor;

    GitHubPackageTagSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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
    public <R extends @Nullable Object> @Nullable R version(final Function<GitHubPackageVersionSelector, R> selection) {
        return cursor.object("version", child -> selection.apply(new GitHubPackageVersionSelectorImpl(child)));
    }
}
