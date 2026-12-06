package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSuggestedReviewerActorSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSuggestedReviewerActorSelectorImpl implements GitHubSuggestedReviewerActorSelector {

    private final Cursor cursor;

    GitHubSuggestedReviewerActorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean isAuthor() {
        return cursor.requiredScalar("isAuthor", LeafType.BOOLEAN);
    }

    @Override
    public boolean isCommenter() {
        return cursor.requiredScalar("isCommenter", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R reviewer(final Function<GitHubActorSelector, R> selection) {
        return cursor.requiredObject("reviewer", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }
}
