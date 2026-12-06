package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubLinkedBranchSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubLinkedBranchSelectorImpl implements GitHubLinkedBranchSelector {

    private final Cursor cursor;

    GitHubLinkedBranchSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R ref(final Function<GitHubRefSelector, R> selection) {
        return cursor.object("ref", child -> selection.apply(new GitHubRefSelectorImpl(child)));
    }
}
