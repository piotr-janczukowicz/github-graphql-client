package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCvssSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCvssSeveritiesSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCvssSeveritiesSelectorImpl implements GitHubCvssSeveritiesSelector {

    private final Cursor cursor;

    GitHubCvssSeveritiesSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cvssV3(final Function<GitHubCvssSelector, R> selection) {
        return cursor.object("cvssV3", child -> selection.apply(new GitHubCvssSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R cvssV4(final Function<GitHubCvssSelector, R> selection) {
        return cursor.object("cvssV4", child -> selection.apply(new GitHubCvssSelectorImpl(child)));
    }
}
