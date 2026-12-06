package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubConvertedToDiscussionEventSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubConvertedToDiscussionEventSelectorImpl implements GitHubConvertedToDiscussionEventSelector {

    private final Cursor cursor;

    GitHubConvertedToDiscussionEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R discussion(final Function<GitHubDiscussionSelector, R> selection) {
        return cursor.object("discussion", child -> selection.apply(new GitHubDiscussionSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }
}
