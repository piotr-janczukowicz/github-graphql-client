package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequiredStatusCheckDescriptionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRequiredStatusCheckDescriptionSelectorImpl implements GitHubRequiredStatusCheckDescriptionSelector {

    private final Cursor cursor;

    GitHubRequiredStatusCheckDescriptionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R app(final Function<GitHubAppSelector, R> selection) {
        return cursor.object("app", child -> selection.apply(new GitHubAppSelectorImpl(child)));
    }

    @Override
    public String context() {
        return cursor.requiredScalar("context", LeafType.STRING);
    }
}
